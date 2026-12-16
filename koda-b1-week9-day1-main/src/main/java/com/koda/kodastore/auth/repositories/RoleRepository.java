package com.koda.kodastore.auth.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.koda.kodastore.auth.models.Role;

public interface RoleRepository extends JpaRepository<Role, String> {

}
