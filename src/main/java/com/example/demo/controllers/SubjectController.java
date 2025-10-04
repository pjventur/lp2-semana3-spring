package com.example.demo.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.Subject;
import com.example.demo.service.CursoService;


@Controller
@RequestMapping("/subject")
public class SubjectController {
	
	@Autowired
    private CursoService subjectService;
	
	@GetMapping("/subject")
    public String mostrarPersonas(Model model) {
		
		List<Subject> lisSubjects = subjectService.obtenerTodosLosCursos();
		System.out.println(lisSubjects.size());
		
        //List<Subject> lisSubjects = new ArrayList();
        //lisSubjects.add(new Subject(0, "SD1212", "Seguridad de Aplicaciones"));
        //lisSubjects.add(new Subject(1, "DS5858", "Programación en Móviles I"));
        //lisSubjects.add(new Subject(2, "ER1212", "Programación en Móviles II"));
        //lisSubjects.add(new Subject(3, "TY858D", "Seguridad de Aplicaciones"));

        model.addAttribute("cursos", lisSubjects);

        return "subjectList";
    }
	
	@GetMapping("/register")
    public String register() {
        return "subjectRegister";
    }
	
	@PostMapping("/guardar-curso")
	public String guardarCurso(
	        @RequestParam("nombreCurso") String nombre,
	        @RequestParam("descripcionCurso") String descripcion, // este campo no existe en tu entidad
	        @RequestParam("profesorCurso") String profesor // tampoco está en la entidad
	) {
	    // Crear objeto Subject
	    Subject nuevoCurso = new Subject();
	    nuevoCurso.setCodigo("TMP" + System.currentTimeMillis()); // Generar un código temporal
	    nuevoCurso.setNombre(nombre);

	    // Guardar en base de datos
	    subjectService.guardarCurso(nuevoCurso);

	    return "redirect:/subject/subject"; // Redirecciona a la lista
	}

}
