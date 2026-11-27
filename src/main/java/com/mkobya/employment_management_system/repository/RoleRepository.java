package com.mkobya.employment_management_system.repository;

import com.mkobya.employment_management_system.modal.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role,Long> {
}
