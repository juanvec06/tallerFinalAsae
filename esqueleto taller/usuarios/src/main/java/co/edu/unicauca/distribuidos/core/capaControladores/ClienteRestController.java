package co.edu.unicauca.distribuidos.core.capaControladores;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.access.prepost.PreAuthorize;


import co.edu.unicauca.distribuidos.core.fachadaServices.DTO.ClienteDTO;
import co.edu.unicauca.distribuidos.core.fachadaServices.services.IClienteService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
// CORS se gestiona en el gateway (los microfrontends solo hablan con el gateway).
public class ClienteRestController {

	@Autowired
	private IClienteService clienteService;

	@GetMapping("/clientes") 
	public ResponseEntity<List<ClienteDTO>> listarClientes() {
		List<ClienteDTO> clientes = clienteService.findAll();
		return ResponseEntity.ok(clientes);
	}

	@GetMapping("/clientes/{id}")
	public ResponseEntity<ClienteDTO> consultarCliente(@PathVariable Integer id) {
		ClienteDTO objCliente = clienteService.findById(id);
		if (objCliente == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(objCliente);
	}

	@GetMapping("/clientes2")
	public ResponseEntity<ClienteDTO> consultarCliente2(@RequestParam Integer id) {
		ClienteDTO objCliente = clienteService.findById(id);
		if (objCliente == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(objCliente);
	}

	@GetMapping("clientes2/{name}/{age}")
	public String getMessage(@PathVariable String name,
			@PathVariable("age") String edad) {
		String msg = String.format("%s es %s años viejo", name, edad);
		System.out.println(msg);
		return msg;
	}

	@GetMapping("consultarClientes")
	public String consultarClientesConVariosParametros(@RequestParam String nombres,
			@RequestParam String apellidos) {
		String msg = String.format("buscando un cliente por nombre: %s, apellidos: %s", nombres, apellidos);
		System.out.println(msg);
		return msg;
	}

	@PostMapping("/clientes")
	//@PreAuthorize("hasAnyRole('ADMIN', 'MODERATOR')") // Solo usuarios con rol ADMIN o MODERATOR pueden acceder a esta ruta
	public ResponseEntity<ClienteDTO> crearCliente(@Valid @RequestBody ClienteDTO cliente) {
		ClienteDTO objCliente = clienteService.save(cliente);
		return ResponseEntity.status(HttpStatus.CREATED).body(objCliente);
	}

	@GetMapping("/clientes/validar-codigo")
	public ResponseEntity<Boolean> validarCodigoUnico(@RequestParam String codigo) {
		boolean disponible = !clienteService.existsByCodigoUnico(codigo);
		return ResponseEntity.ok(disponible);
	}

	@PutMapping("/clientes/{id}")
	public ResponseEntity<ClienteDTO> actualizarCliente(@RequestBody ClienteDTO cliente, @PathVariable Integer id) {
		ClienteDTO clienteActual = clienteService.findById(id);
		if (clienteActual == null) {
			return ResponseEntity.notFound().build();
		}
		ClienteDTO objCliente = clienteService.update(id, cliente);
		return ResponseEntity.ok(objCliente);
	}

	@DeleteMapping("/clientes/{id}")
	public ResponseEntity<Void> eliminarCliente(@PathVariable Integer id) {
		ClienteDTO clienteActual = clienteService.findById(id);
		if (clienteActual == null) {
			return ResponseEntity.notFound().build();
		}
		clienteService.delete(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/clientes/listarCabeceras")
	public void listarCabeceras(@RequestHeader Map<String, String> headers) {
		System.out.println("cabeceras");
		headers.forEach((key, value) -> {
			System.out.println(String.format("Cabecera '%s' = %s", key, value));
		});
	}

}
