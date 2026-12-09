package com.mx.Empleados.Services;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.Empleados.Entity.Jobs;
import com.mx.Empleados.Repository.JobsRepository;

@Service
public class JobServImp implements JobService {

	@Autowired
	JobsRepository jobsRepository;

	@Transactional(readOnly = true)
	@Override
	public List<Jobs> mostrar(Integer idJob) {
	
		List<Jobs> listaJ = new ArrayList<>();

		if (idJob == null) {
			return null;
		}

		for (Jobs j : (List<Jobs>) jobsRepository.findAll()) {

			if (Objects.equals(j.getIdJob(), idJob)) {
				listaJ.add(j);
				break;
			}
		}

		return listaJ;
	}

	@Transactional
	@Override
	public String guardar(Jobs job) {

		if (job == null) {
			return "No hay datos que buscar";
		}
		for (Jobs e : jobsRepository.findAll()) {

			if (e.getIdJob().equals(job.getIdJob())) {
				return "Ese Trabajo nombre ya existe";
			} else if (e.getNameJ().equals(job.getNameJ())) {
				return "Ese Trabajo ID ya existe";
			}

		}
		jobsRepository.save(job);
		return "Trabajo guardado con exito";
	}

}
