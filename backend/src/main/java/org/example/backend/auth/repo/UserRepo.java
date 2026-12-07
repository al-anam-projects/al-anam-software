package org.example.backend.auth.repo;

import org.example.backend.auth.entity.Role;
import org.example.backend.auth.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepo extends JpaRepository<Users,Long> {

    Users findByEmailAndDeletedAtIsNull(String email);

    List<Users> findAllByRoleAndDeletedAtIsNull(Role role);

}
