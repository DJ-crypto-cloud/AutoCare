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
@Table(name = "tipo_servicio")
public class TipoServicioEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idTipoServicio;
	@Column(length = 80)
	private String nombre;
	@Column(length = 250)
	private String descripcion;
	@Column(length = 15)
	private String categoria;
	private Integer intervaloKm;
	@Column(precision = 10, scale = 2)
	private BigDecimal costoBase = BigDecimal.ZERO;
	private boolean activo = true;

}
