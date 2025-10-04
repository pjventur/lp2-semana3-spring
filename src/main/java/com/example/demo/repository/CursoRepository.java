package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Subject;

public interface CursoRepository extends JpaRepository<Subject, Integer> {
	

}
