package com.uisrael.autocare.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "repuesto")
public class RepuestoEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idRepuesto;
	@Column(length = 30)
	private String codigo;
	@Column(length = 100)
	private String nombre;
	@Column(length = 250)
	private String descripcion;
	@Column(precision = 10, scale = 2)
	private BigDecimal precioUnitario;
	private int stockActual;
	private int stockMinimo;
	private boolean activo = true;

}
