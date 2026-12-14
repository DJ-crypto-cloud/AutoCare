package com.uisrael.autocare.infraestructura.persistencia.jpa;

import java.io.Serializable;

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
@Table(name = "tecnico")
public class TecnicoEntity implements Serializable {

	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idTecnico;
	@Column(length = 80)
	private String especialidad;
	@Column(length = 15)
	private String telefono;
	private boolean disponible = true;
	private boolean activo = true;

	@ManyToOne
	@JoinColumn(name = "id_usuario")
	private UsuarioEntity fkUsuario;

}
