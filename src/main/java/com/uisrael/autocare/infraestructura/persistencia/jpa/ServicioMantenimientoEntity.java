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
@Table(name = "servicio_mantenimiento")
public class ServicioMantenimientoEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idServicio;
	@Column(length = 20)
	private String estado = "SOLICITADO";
	@Column(length = 500)
	private String descripcionSolicitud;
	private int kilometrajeIngreso;
	private LocalDateTime fechaSolicitud = LocalDateTime.now();
	private LocalDateTime fechaInicio;
	private LocalDateTime fechaFinalizacion;
	private LocalDateTime fechaEntrega;
	@Column(precision = 10, scale = 2)
	private BigDecimal costoManoObra = BigDecimal.ZERO;
	@Column(precision = 10, scale = 2)
	private BigDecimal costoRepuestos = BigDecimal.ZERO;
	@Column(precision = 10, scale = 2)
	private BigDecimal costoTotal = BigDecimal.ZERO;
	@Column(length = 500)
	private String observaciones;
	@Column(length = 300)
	private String motivoCancelacion;

	@ManyToOne
	@JoinColumn(name = "id_vehiculo")
	private VehiculoEntity fkVehiculo;

	@ManyToOne
	@JoinColumn(name = "id_tecnico")
	private TecnicoEntity fkTecnico;

	@ManyToOne
	@JoinColumn(name = "id_tipo_servicio")
	private TipoServicioEntity fkTipoServicio;

	@ManyToOne
	@JoinColumn(name = "id_usuario_registro")
	private UsuarioEntity fkUsuarioRegistro;

}
