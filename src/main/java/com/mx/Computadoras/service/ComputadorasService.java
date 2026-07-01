package com.mx.Computadoras.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.Computadoras.dao.IComputadorasDao;
import com.mx.Computadoras.dominio.Computadoras;

@Service
public class ComputadorasService implements IComputadoraService{

	@Autowired
	private IComputadorasDao dao;
	
	//INYECCIN DE DEPENDENCIA
	@Override
	public Computadoras guardar(Computadoras compu) {
		return dao.save(compu);
	}

	@Override
	public Computadoras editar(Computadoras compu) {
		return dao.save(compu);
	}

	@Override
	public Computadoras buscar(int id) {
		return dao.findById(id).orElse(null);
	}

	@Override
	public void eliminar(int id) {
		dao.deleteById(id);
	}

	@Override
	public List<Computadoras> listar() {
		return (List<Computadoras>) dao.findAll();
	}

}
