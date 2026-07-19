package com.keshav.authService.auth.security;

import com.keshav.authService.common.exception.ResourceNotFoundException;
import com.keshav.authService.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) {

        return userRepository.findByEmail(email)
                .map(AuthenticatedUser::new)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found.")
                );
    }
}