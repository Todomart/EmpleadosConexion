package com.mx.Empleados.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Empleados.Entity.Employees;
import com.mx.Empleados.Repository.JobsRepository;
import com.mx.Empleados.Services.EmployeeServImp;

@RestController
@RequestMapping(path = "EmployeeWS")
@CrossOrigin
public class EmployeeWS {

	@Autowired
	EmployeeServImp employeeServImp;
	@Autowired
	JobsRepository jobsRepo;
	
	
	
	// ----------------------------------------------------------------
	// http://localhost:9000/EmployeeWS/mostrar
	@GetMapping(path = "mostrar")
	public List<Employees> mostrar() {
		
		return employeeServImp.mostrar();
	}

	// ----------------------------------------------------------------
	// http://localhost:9000/EmployeeWS/guardar
	@PostMapping(path = "guardar")
	public ResponseEntity<?> guardar(@RequestBody Employees employee) {
	    try {
	      
	        
	        if (!jobsRepo.existsById(employee.getJob().getIdJob())) {
	           return new ResponseEntity<String>("Ingrese id existente",HttpStatus.OK);
	        }

	        
	        String response = employeeServImp.guardar(employee);

	     
	        if ("NO hay datos validos".equals(response)) {
	            return new ResponseEntity<String>("Campo faltante",HttpStatus.OK);
	        }
	        if ("Guardado con exito".equals(response)) {
	            return new ResponseEntity<Employees>(employee, HttpStatus.CREATED);
	        }

	       
	        return new ResponseEntity<String>("No hay registros",HttpStatus.OK);

	    } catch (Exception e) {
	        return new ResponseEntity<String>("Error al registrar: " + e.getMessage(),HttpStatus.OK);
	    }
	}
	
	

}
