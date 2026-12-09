package com.mx.Empleados.Entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "EMPLOYEE_WORKED_HOURS")
@Data
public class EmployeeWorkedHours {

	@Id
	@Column(name ="ID")
	private Integer idHoras;
	
	@Column(name ="WORKED_HOURS")
	private Float horas;
	
	@Column(name = "WORKED_DATE")
	private LocalDate dias;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="ID_EMPLOYEE")
	private Employees employee;
}
