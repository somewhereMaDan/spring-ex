package com.dev_madan.store.repositories;

import com.dev_madan.store.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {

}
