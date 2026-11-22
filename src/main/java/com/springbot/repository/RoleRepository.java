package com.springbot.repository;

import com.springbot.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoleRepository extends JpaRepository<User, Long> {
    List<User> findByRolesContaining(String role);
    List<User> findByRoles(String... roles);
}
