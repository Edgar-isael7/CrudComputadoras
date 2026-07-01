package com.mx.Computadoras.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mx.Computadoras.dominio.Computadoras;

@Repository //marca la interface como acceso a datos
public interface IComputadorasDao extends CrudRepository<Computadoras, Integer>{

}
