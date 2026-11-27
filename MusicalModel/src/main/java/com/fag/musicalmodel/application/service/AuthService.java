package com.fag.musicalmodel.application.service;

import com.fag.musicalmodel.adapters.outbound.repository.JpaUsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class AuthService implements UserDetailsService {

    @Autowired
    private JpaUsuarioRepository jpaUsuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        String email = username == null ? "" : username.trim().toLowerCase(Locale.ROOT);
        return jpaUsuarioRepository.findUserByEmail(email).orElseThrow(() -> new UsernameNotFoundException(username));
    }


}
