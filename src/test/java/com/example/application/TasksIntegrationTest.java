package com.example.application;

import com.example.application.auth.model.AccountUser;
import com.example.application.auth.repository.AccountUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Testcontainers
@SpringBootTest
@AutoConfigureMockMvc
class TasksIntegrationTest {

    @Container
    @ServiceConnection
    static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer("postgres:17-alpine");

    private static final String TEST_PASSWORD = "integration-test-password";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AccountUserRepository accountUserRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private String username;
    private String otherUsername;

    @BeforeEach
    void createTestAccounts() {
        String uniqueSuffix = UUID.randomUUID().toString();
        username = "user-" + uniqueSuffix;
        otherUsername = "other-" + uniqueSuffix;
        accountUserRepository.save(new AccountUser(username, passwordEncoder.encode(TEST_PASSWORD), "USER"));
        accountUserRepository.save(new AccountUser(otherUsername, passwordEncoder.encode(TEST_PASSWORD), "USER"));
    }

    @Test
    void rejectsAnonymousRequestsToTaskApi() throws Exception {
        mockMvc.perform(get("/api/v1/tasks"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void authenticatesDatabaseAccountWithSessionLogin() throws Exception {
        MockHttpSession session = (MockHttpSession) mockMvc.perform(post("/login")
                        .with(csrf())
                        .param("username", username)
                        .param("password", TEST_PASSWORD))
                .andExpect(authenticated().withUsername(username))
                .andReturn()
                .getRequest()
                .getSession(false);

        assertNotNull(session);
        mockMvc.perform(get("/api/v1/tasks").session(session))
                .andExpect(status().isOk());
    }

    @Test
    void createsAndRetrievesTaskForAuthenticatedOwner() throws Exception {
        String taskId = createTask("Integration test task", username);

        mockMvc.perform(get("/api/v1/tasks/{id}", taskId).with(user(username)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(taskId))
                .andExpect(jsonPath("$.title").value("Integration test task"));
    }

    @Test
    void rejectsBlankTaskTitle() throws Exception {
        mockMvc.perform(post("/api/v1/tasks")
                        .with(user(username))
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"   \"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void returnsNotFoundForUnknownTask() throws Exception {
        mockMvc.perform(get("/api/v1/tasks/{id}", UUID.randomUUID()).with(user(username)))
                .andExpect(status().isNotFound());
    }

    @Test
    void updatesAndDeletesTaskOwnedByAuthenticatedUser() throws Exception {
        String taskId = createTask("Initial title", username);

        mockMvc.perform(put("/api/v1/tasks/{id}", taskId)
                        .with(user(username))
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Updated title\",\"completed\":true}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Updated title"))
                .andExpect(jsonPath("$.completed").value(true));

        mockMvc.perform(delete("/api/v1/tasks/{id}", taskId).with(user(username)).with(csrf()))
                .andExpect(status().isNoContent());
    }

    @Test
    void doesNotAllowOneAccountToAccessAnotherAccountsTasks() throws Exception {
        String taskId = createTask("Private task", username);

        mockMvc.perform(get("/api/v1/tasks/{id}", taskId).with(user(otherUsername)))
                .andExpect(status().isNotFound());
        mockMvc.perform(put("/api/v1/tasks/{id}", taskId)
                        .with(user(otherUsername))
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Stolen title\",\"completed\":true}"))
                .andExpect(status().isNotFound());
        mockMvc.perform(delete("/api/v1/tasks/{id}", taskId).with(user(otherUsername)).with(csrf()))
                .andExpect(status().isNotFound());
        mockMvc.perform(get("/api/v1/tasks").with(user(otherUsername)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content.length()").value(0));
    }

    @Test
    void requiresCsrfTokenForTaskMutations() throws Exception {
        mockMvc.perform(post("/api/v1/tasks")
                        .with(user(username))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"CSRF protected\"}"))
                .andExpect(status().isForbidden());
    }

    private String createTask(String title, String taskOwner) throws Exception {
        String response = mockMvc.perform(post("/api/v1/tasks")
                        .with(user(taskOwner))
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"" + title + "\"}"))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();
        return com.jayway.jsonpath.JsonPath.read(response, "$.id");
    }
}
