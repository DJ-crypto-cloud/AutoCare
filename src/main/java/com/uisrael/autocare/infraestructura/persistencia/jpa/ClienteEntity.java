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
@Table(name = "cliente")
public class ClienteEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idCliente;
	@Column(length = 15)
	private String tipoCliente = "PARTICULAR";
	@Column(length = 15)
	private String tipoIdentificacion;
	@Column(length = 13)
	private String identificacion;
	@Column(length = 100)
	private String nombres;
	@Column(length = 80)
	private String apellidos;
	@Column(length = 15)
	private String telefono;
	@Column(length = 120)
	private String correo;
	@Column(length = 200)
	private String direccion;
	private boolean activo = true;
	private LocalDateTime fechaRegistro = LocalDateTime.now();

	@ManyToOne
	@JoinColumn(name = "id_usuario")
	private UsuarioEntity fkUsuario;

}
