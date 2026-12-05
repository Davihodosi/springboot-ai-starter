package com.example.application.auth.service;

import com.example.application.auth.model.AccountUser;
import com.example.application.auth.repository.AccountUserRepository;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AccountUserDetailsService implements UserDetailsService {

    private final AccountUserRepository accountUserRepository;

    public AccountUserDetailsService(AccountUserRepository accountUserRepository) {
        this.accountUserRepository = accountUserRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        AccountUser account = accountUserRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Account not found"));
        return User.withUsername(account.getUsername())
                .password(account.getPasswordHash())
                .authorities(AuthorityUtils.createAuthorityList("ROLE_" + account.getRole()))
                .disabled(!account.isEnabled())
                .build();
    }
}
