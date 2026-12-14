package com.uisrael.autocare.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "diagnostico")
public class DiagnosticoEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idDiagnostico;
	@Column(length = 1000)
	private String descripcion;
	@Column(precision = 10, scale = 2)
	private BigDecimal costoEstimadoManoObra = BigDecimal.ZERO;
	@Column(precision = 10, scale = 2)
	private BigDecimal costoEstimadoRepuestos = BigDecimal.ZERO;
	@Column(precision = 10, scale = 2)
	private BigDecimal presupuestoTotal = BigDecimal.ZERO;
	private LocalDateTime fechaDiagnostico = LocalDateTime.now();
	@Column(length = 15)
	private String estadoAprobacion = "PENDIENTE";
	private LocalDateTime fechaAprobacion;
	@Column(length = 300)
	private String observacionAprobacion;

	@ManyToOne
	@JoinColumn(name = "id_servicio")
	private ServicioMantenimientoEntity fkServicio;

}
