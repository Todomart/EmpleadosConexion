package com.mx.Empleados.Services;

import java.util.List;

import com.mx.Empleados.Entity.Employees;
import com.mx.Empleados.Entity.Genders;


public interface GenderServicio {

	public List<Genders> mostrar();
	
	public String guardar(Genders gender);
	
	public Genders buscar(Genders gender);
	
	public boolean editar(Genders gender);
	
	public boolean eliminar(Integer idGender);
	
	
}
