package com.mx.Computadoras.service;

import java.util.List;

import com.mx.Computadoras.dominio.Computadoras;

public interface IComputadoraService {

	Computadoras guardar(Computadoras compu);
	
	Computadoras editar(Computadoras compu);
	
	Computadoras buscar(int id);
	
	void eliminar(int id);
	
	List<Computadoras> listar();
	
}
