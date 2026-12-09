package com.mx.Empleados.Services;

import java.util.List;

import com.mx.Empleados.Entity.Employees;
import com.mx.Empleados.Entity.Jobs;

public interface JobService {

	
	public List<Jobs> mostrar(Integer idJob);
	
	public String guardar(Jobs job);
	
	

}
