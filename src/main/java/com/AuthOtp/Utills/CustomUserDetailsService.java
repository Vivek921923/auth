package com.AuthOtp.Utills;

import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username) {

        if ("vivek".equals(username)) {
            return User.builder()
                    .username("vivek")
                    .password("$2a$10$7QJ8rKZ8yFqQ9kTzFhJ9E.OxJ7y7Z1mY9Zl6r2Wj8lCkY3F5ZQW7y") // bcrypt of 1234
                    .roles("USER")
                    .build();
        }

        throw new UsernameNotFoundException("User not found");
    }
}
