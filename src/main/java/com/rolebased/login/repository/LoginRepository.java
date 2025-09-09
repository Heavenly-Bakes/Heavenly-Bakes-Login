package com.rolebased.login.repository;

import com.rolebased.login.dto.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LoginRepository extends JpaRepository<User, Integer> {
    Optional<User> findByUsername(String username);
}
