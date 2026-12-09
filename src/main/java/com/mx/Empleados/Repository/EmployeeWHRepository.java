package com.mx.Empleados.Repository;

import org.springframework.data.repository.CrudRepository;

import com.mx.Empleados.Entity.EmployeeWorkedHours;

public interface EmployeeWHRepository extends CrudRepository<EmployeeWorkedHours,Integer> {

}
