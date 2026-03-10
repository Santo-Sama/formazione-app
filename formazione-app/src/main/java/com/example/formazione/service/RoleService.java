package com.example.formazione.service;

import com.example.formazione.model.Role;
import com.example.formazione.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class RoleService {
    
    private final RoleRepository roleRepository;
    
    public List<Role> findAll() {
        return roleRepository.findAll();
    }
    
    public Optional<Role> findById(Long id) {
        return roleRepository.findById(id);
    }
    
    public Optional<Role> findByNome(String nome) {
        return roleRepository.findByNome(nome);
    }
    
    public Role save(Role role) {
        return roleRepository.save(role);
    }
    
    public void delete(Long id) {
        roleRepository.deleteById(id);
    }
    
    public boolean existsByNome(String nome) {
        return roleRepository.existsByNome(nome);
    }
}
