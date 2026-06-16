package co.edu.unicauca.distribuidos.core.capaAccesoADatos.models;

import java.util.Date;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClienteEntity {
	private Integer id;

	@NotEmpty(message = "{NotEmpty.cliente.nombre}")
	private String nombre;

	@NotEmpty(message = "{NotEmpty.cliente.apellido}")
	private String apellido;

	@NotEmpty(message = "{NotEmpty.cliente.email}")
	@Email(message = "{Email.cliente.email}")
	private String email;

	@NotEmpty(message = "{NotEmpty.cliente.codigoUnico}")
	private String codigoUnico;

	private Date createAt;
}
