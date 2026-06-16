
package co.edu.unicauca.asae.usuarios.capaControladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.edu.unicauca.asae.usuarios.fachadaServices.DTO.UsuarioDTO;
import co.edu.unicauca.asae.usuarios.fachadaServices.services.IUsuarioService;


@RestController
@RequestMapping("/api")
public class UsuarioRestController {

	@Autowired
	private IUsuarioService usuarioService;

	@GetMapping("/usuarios")
	//@PreAuthorize("hasAnyRole('ADMIN', 'MODERATOR')") // Solo usuarios con rol ADMIN o MODERATOR pueden acceder a esta ruta
	public List<UsuarioDTO> listarUsuarios() {
		return usuarioService.findAll();
	}

	@GetMapping("/usuarios/{id}")
	@PreAuthorize("hasAnyRole('ADMIN')") // Solo usuarios con rol ADMIN pueden acceder a esta ruta
	public UsuarioDTO consultarUsuario(@PathVariable Integer id) {
		UsuarioDTO objProducto = null;
		objProducto = usuarioService.findById(id);
		return objProducto;
	}


}
