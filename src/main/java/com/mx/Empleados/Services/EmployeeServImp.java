package com.mx.Empleados.Services;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.Empleados.Entity.Employees;
import com.mx.Empleados.Repository.EmployeesRepository;

@Service
public class EmployeeServImp implements EmployeesService {

	@Autowired
	private EmployeesRepository employeeRepo;

	// ------------------------------------------------------------

	@Transactional(readOnly = true)
	@Override
	public List<Employees> mostrar() {

		return (List<Employees>) employeeRepo.findAll();

	}

	// -------------------------------------------------------------

	@Transactional
	public String guardar(Employees employee) {

		if (employee == null) {
			return "NO hay datos validos";
		}
		
		LocalDate fechaNacimiento = employee.getBirth();
		
		if (fechaNacimiento == null) {
			return "NO hay datos";
		}
		
		LocalDate hoy = LocalDate.now();
		// Calcular la edad viendo el tiempo entre las dos fechas y trayendo en
		int edad = Period.between(fechaNacimiento, hoy).getYears();

		if (edad < 18) {
			return "Edad menor a la minima establecida: " + edad;
		}
		
		

		for (Employees e : mostrar()) {

			if (e.getIdEmployee().equals(employee.getIdEmployee())) {
				return "Registro con ese ID ya existe";
			} else if (e.getNameE().equals(employee.getNameE()) && e.getLastName().equals(employee.getLastName())) {
				return "Registro con ese Apellido ya existe";
			}
		}
		employeeRepo.save(employee);return"Guardado con exito";
	}


	

	// -------------------------------------------------------------
	@Transactional(readOnly = true)
	@Override
	public Employees buscar(Integer idEmp) {

		if (idEmp == null) {
			return null;
		}
		return employeeRepo.findById(idEmp).orElse(null);

	}

	// -------------------------------------------------------------

	@Override
	public boolean editar(Employees employee) {

		return false;

	}

	// -------------------------------------------------------------

	@Override
	public boolean eliminar(Integer idEmp) {
		// TODO Auto-generated method stub
		return false;
	}

}
