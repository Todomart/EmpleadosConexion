package com.mx.Empleados.Services;

import java.util.List;

import com.mx.Empleados.Entity.Employees;


public interface EmployeesService {

	
	public List<Employees> mostrar();
	
	public String guardar(Employees employee);
	
	public Employees buscar(Integer idEmp);
	
	public boolean editar(Employees employee);
	
	public boolean eliminar(Integer idEmp);
	
}