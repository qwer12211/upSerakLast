package com.example.pw4.repository;

import com.example.pw4.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.lang.NonNull;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    @NonNull
    Page<User> findAll(@NonNull Pageable pageable);

    Page<User> findByUsernameContainingIgnoreCase(String username, Pageable pageable);

    Optional<User> findByUsername(String username);

    Optional<User> findByEmail(String email);

    Page<User> findByDeletedTrue(Pageable pageable);

    Page<User> findByDeletedFalse(Pageable pageable);

    java.util.List<User> findByDeletedFalse();
}
