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
@Table(name ="EMPLOYEES")
@Data

public class Employees {
	
	@Id
	@Column(name ="ID")
	private Integer idEmployee;
	
	@Column(name ="NAME_EMP")
	private String nameE;
	
	@Column(name ="LAST_NAME")
	private String lastName;
	
	@Column(name ="BIRTH_DATE")
	private  LocalDate birth;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="ID_GENDER")
	private Genders gender;
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="ID_JOB")
	private Jobs job;
	
	@OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
	@JsonIgnore
	private List<EmployeeWorkedHours> listaHoras = new ArrayList<>();

}
