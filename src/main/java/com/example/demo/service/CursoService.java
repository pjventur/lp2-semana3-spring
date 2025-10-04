package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Subject;
import com.example.demo.repository.CursoRepository;

@Service
public class CursoService {
    
    @Autowired
    private CursoRepository cursoRepository;

    public List<Subject> obtenerTodosLosCursos() {
        return cursoRepository.findAll();
    }
    
    public Subject guardarCurso(Subject subject) {
        return cursoRepository.save(subject);
    }
    
}
