package br.com.fiap.spring_security_api.repository;

import br.com.fiap.spring_security_api.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
