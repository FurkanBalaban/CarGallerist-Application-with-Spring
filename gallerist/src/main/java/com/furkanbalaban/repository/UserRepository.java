package com.furkanbalaban.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;
import org.yaml.snakeyaml.events.Event.ID;

import com.furkanbalaban.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
	
	 Optional<User> findByUsername(String username);
	 
	

}
