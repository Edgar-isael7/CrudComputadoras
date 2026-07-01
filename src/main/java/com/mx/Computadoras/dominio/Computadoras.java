package com.mx.Computadoras.dominio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity //indica que la clase representa una tabla en la bd
@Table(name = "COMPUTADORAS_DB") //permite especificar el nombre de la tabla
public class Computadoras {
	
	@Id//indica cual atributo es la pk de la tabla
	@Column(name = "ID_COMPU")//relaciona un atributo con una columna de la tabla
	private Integer id;
	@Column(name ="MARCA")
	private String marca;
	@Column(name ="MODELO")
	private String modelo;
	@Column(name ="RAM")
	private String ram;
	@Column(name ="PRECIO")
	private Double precio;
	
	public Computadoras(Integer id, String marca, String modelo, String ram, Double precio) {
		super();
		this.id = id;
		this.marca = marca;
		this.modelo = modelo;
		this.ram = ram;
		this.precio = precio;
	}

	public Computadoras() {
	}

	@Override
	public String toString() {
		return "Computadoras [id=" + id + ", marca=" + marca + ", modelo=" + modelo + ", ram=" + ram + ", precio="
				+ precio + "]";
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getRam() {
		return ram;
	}

	public void setRam(String ram) {
		this.ram = ram;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}
	
	
	
	
}
