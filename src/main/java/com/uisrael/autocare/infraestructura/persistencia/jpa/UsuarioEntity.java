package com.uisrael.autocare.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "usuario")
public class UsuarioEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idUsuario;
	@Column(length = 20)
	private String rol;
	@Column(length = 50)
	private String nombreUsuario;
	@Column(length = 120)
	private String correo;
	@Column(length = 100)
	private String contrasena;
	@Column(length = 80)
	private String nombres;
	@Column(length = 80)
	private String apellidos;
	private boolean activo = true;
	private LocalDateTime fechaCreacion = LocalDateTime.now();

}
