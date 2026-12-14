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
@Table(name = "actividad_servicio")
public class ActividadServicioEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idActividad;
	@Column(length = 500)
	private String descripcion;
	@Column(precision = 5, scale = 2)
	private BigDecimal horasTrabajo = BigDecimal.ZERO;
	private LocalDateTime fechaRegistro = LocalDateTime.now();

	@ManyToOne
	@JoinColumn(name = "id_servicio")
	private ServicioMantenimientoEntity fkServicio;

}
