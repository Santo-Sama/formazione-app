package com.example.formazione.repository;

import com.example.formazione.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    
    Optional<Role> findByNome(String nome);
    
    boolean existsByNome(String nome);
}
