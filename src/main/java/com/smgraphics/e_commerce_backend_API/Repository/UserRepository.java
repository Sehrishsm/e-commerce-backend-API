package com.smgraphics.e_commerce_backend_API.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smgraphics.e_commerce_backend_API.Model.User;


public interface UserRepository extends JpaRepository<User, Long>{
    Optional<User> findByEmail(String email);
}
