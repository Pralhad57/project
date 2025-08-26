package com.spring.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.spring.Entity.Presentation;
import com.spring.Entity.User;

public interface userRepository extends JpaRepository<User, Integer> {

	Optional<User> findBymail(String mail);

	Optional<User> findBymailAndPassword(String mail, String password);

	@Query("SELECT p FROM User u JOIN u.presentation p WHERE p.pid = :pid")
	Optional<Presentation> findPresentationById(@Param("pid") Integer pid);

}
