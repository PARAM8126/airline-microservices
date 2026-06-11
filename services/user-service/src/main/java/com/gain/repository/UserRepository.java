package com.gain.repository;

import com.gain.enums.UserRole;
import com.gain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.Set;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);


//    Optional<User> findOptionalByEmail(String email);

    Set<User> findByRole(UserRole role);

}
