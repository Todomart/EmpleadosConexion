package com.mx.Empleados.Services;

import java.util.List;

import com.mx.Empleados.Entity.EmployeeWorkedHours;



public interface EmployeeWHService {

    public List<EmployeeWorkedHours> mostrar();
	
	public String guardar(EmployeeWorkedHours employeeWH);
	
	public EmployeeWorkedHours buscar(EmployeeWorkedHours employeeWH);
	
	public boolean editar(EmployeeWorkedHours employeeWH);
	
	public boolean eliminar(Integer idEmpWH);
	
	
	
}
