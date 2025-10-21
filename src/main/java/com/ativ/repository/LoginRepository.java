package com.ativ.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ativ.entidade.Login;

public interface LoginRepository extends JpaRepository <Login, Long> {
	 Login findByUsername(String username);

}
