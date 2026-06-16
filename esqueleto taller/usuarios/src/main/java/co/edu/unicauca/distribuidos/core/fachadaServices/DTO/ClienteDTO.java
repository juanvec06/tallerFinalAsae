package co.edu.unicauca.distribuidos.core.fachadaServices.DTO;

import java.util.Date;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClienteDTO {
	private Integer id;

	@NotBlank(message = "{NotBlank.clienteDTO.nombre}")
	@Size(min = 2, max = 50, message = "{Size.clienteDTO.nombre}")
	private String nombre;

	@NotBlank(message = "{NotBlank.clienteDTO.apellido}")
	@Size(min = 2, max = 50, message = "{Size.clienteDTO.apellido}")
	private String apellido;

	@NotBlank(message = "{NotBlank.clienteDTO.email}")
	@Email(message = "{Email.clienteDTO.email}")
	private String email;

	@NotBlank(message = "{NotBlank.clienteDTO.codigoUnico}")
	@Size(min = 3, max = 20, message = "{Size.clienteDTO.codigoUnico}")
	private String codigoUnico;

	private Date createAt;
}
