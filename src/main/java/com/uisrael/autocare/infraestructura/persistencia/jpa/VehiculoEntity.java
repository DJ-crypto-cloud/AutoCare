package com.uisrael.autocare.infraestructura.persistencia.jpa;

import java.io.Serializable;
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
@Table(name = "vehiculo")
public class VehiculoEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idVehiculo;
	@Column(length = 10)
	private String placa;
	@Column(length = 50)
	private String marca;
	@Column(length = 50)
	private String modelo;
	private int anio;
	@Column(length = 30)
	private String color;
	@Column(length = 30)
	private String numeroChasis;
	private int kilometrajeActual;
	private boolean activo = true;
	private LocalDateTime fechaRegistro = LocalDateTime.now();

	@ManyToOne
	@JoinColumn(name = "id_cliente")
	private ClienteEntity fkCliente;

}
