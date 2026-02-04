package com.twg.springboot.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.twg.springboot.Entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
	@Query(value = "select u from Users u where u.username = :username LIMIT 1")
	public User findByUsername(String username);
}
