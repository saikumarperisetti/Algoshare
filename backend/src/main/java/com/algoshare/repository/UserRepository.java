package com.algoshare.repository;

//Spring Data JPA gives CRUD operations without writing SQL queries
import org.springframework.data.jpa.repository.JpaRepository;

import com.algoshare.model.User;
import java.util.Optional;

//JpaRepository<User, Long>
//User -> entity to map
//Long -> data type of primary key
public interface UserRepository extends JpaRepository<User, Long> {
    //Custom query method to find user by email
    //Spring automatically converts this into:
    // SELECT * FROM users WHERE email = ?
    Optional<User> findByEmail(String email);
}
