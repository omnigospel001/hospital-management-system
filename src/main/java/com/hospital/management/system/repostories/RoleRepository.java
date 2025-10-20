package com.hospital.management.system.repostories;

import com.hospital.management.system.enums.RoleName;
import com.hospital.management.system.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleName name);
}

