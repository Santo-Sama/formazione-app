package com.example.formazione.service;

import com.example.formazione.model.User;
import com.example.formazione.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Collections;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    
    private final UserRepository userRepository;
    
    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("Utente non trovato: " + username));
        
        if (!user.getAttivo()) {
            throw new UsernameNotFoundException("Utente disattivato: " + username);
        }
        
        String roleName = user.getRuolo() != null ? 
            "ROLE_" + user.getRuolo().getNome() : "ROLE_UTENTE";
        
        return new org.springframework.security.core.userdetails.User(
            user.getUsername(),
            user.getPassword(),
            user.getAttivo(),
            true,
            true,
            true,
            Collections.singletonList(new SimpleGrantedAuthority(roleName))
        );
    }
}
