package com.mx.Empleados.Repository;

import org.springframework.data.repository.CrudRepository;

import com.mx.Empleados.Entity.Employees;

public interface EmployeesRepository extends CrudRepository<Employees,Integer> {

}
