package com.mx.Empleados.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Empleados.Entity.Employees;
import com.mx.Empleados.Entity.Jobs;
import com.mx.Empleados.Services.JobServImp;

@RestController
@RequestMapping(path = "JobWS")
@CrossOrigin
public class JobWS {

	@Autowired
	JobServImp jobServImp;

	// http://localhost:9000/JobsWS/mostrar/1
	@GetMapping(path = "mostrar/{idJob}")
	public List<Jobs> mostrar(@PathVariable("idJob") Integer idJob) {

		List<Jobs> resultado = new ArrayList<>();

		try {

			resultado = jobServImp.mostrar(idJob);
		} catch (Exception e) {
			//me salia error con el return new ResponseEnttity<String();
			System.err.println("Error al mostrar trabajo: " + e.getMessage());
		}

		return resultado;
	}

	// http://localhost:9000/JobWS/guardar
	@PostMapping(path = "guardar")
	public ResponseEntity<?> guardar(@RequestBody Jobs job) {
		try {

			String response = jobServImp.guardar(job);

			if ("No hay datos que buscar".equals(response)) {
				return new ResponseEntity<String>("No hay datos que buscar", HttpStatus.OK);
			} else if ("Ese Trabajo nombre ya existe".equals(response) || "Ese Trabajo ID ya existe".equals(response)) {
				return new ResponseEntity<String>("Datos repetidos, existentes en memoria", HttpStatus.OK);
			} else if ("Trabajo guardado con exito".equals(response)) {

				return new ResponseEntity<Jobs>(job, HttpStatus.CREATED);
			}

			return new ResponseEntity<String>("Respuesta no esperada: " + response, HttpStatus.OK);

		} catch (Exception e) {

			return new ResponseEntity<String>("Error al registrar: " + e.getMessage(), HttpStatus.OK);
		}
	}

}
