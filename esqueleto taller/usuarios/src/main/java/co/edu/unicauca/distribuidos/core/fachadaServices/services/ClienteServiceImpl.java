package co.edu.unicauca.distribuidos.core.fachadaServices.services;

import java.util.Date;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.stereotype.Service;

import co.edu.unicauca.distribuidos.core.capaAccesoADatos.models.ClienteEntity;
import co.edu.unicauca.distribuidos.core.capaAccesoADatos.repositories.UsuarioRepository;
import co.edu.unicauca.distribuidos.core.fachadaServices.DTO.ClienteDTO;
import co.edu.unicauca.distribuidos.core.fachadaServices.exceptions.ReglaNegocioException;

@Service
public class ClienteServiceImpl implements IClienteService {

	private UsuarioRepository servicioAccesoBaseDatos;

	private ModelMapper modelMapper;

	public ClienteServiceImpl(UsuarioRepository servicioAccesoBaseDatos, ModelMapper modelMapper) {
		this.servicioAccesoBaseDatos = servicioAccesoBaseDatos;
		this.modelMapper = modelMapper;
	}

	@Override
	public List<ClienteDTO> findAll() {

		List<ClienteEntity> clientesEntity = this.servicioAccesoBaseDatos.findAll();
		List<ClienteDTO> clientesDTO = this.modelMapper.map(clientesEntity, new TypeToken<List<ClienteDTO>>() {
		}.getType());
		return clientesDTO;
	}

	@Override
	public ClienteDTO findById(Integer id) {
		ClienteEntity objCLienteEntity = this.servicioAccesoBaseDatos.findById(id);
		if (objCLienteEntity == null) {
			return null;
		}
		ClienteDTO clienteDTO = this.modelMapper.map(objCLienteEntity, ClienteDTO.class);
		return clienteDTO;
	}

	@Override
	public ClienteDTO save(ClienteDTO cliente) {
		if (servicioAccesoBaseDatos.existsByEmail(cliente.getEmail())) {
			throw new ReglaNegocioException("Ya existe un cliente con el correo " + cliente.getEmail());
		}
		if (servicioAccesoBaseDatos.existsByCodigoUnico(cliente.getCodigoUnico())) {
			throw new ReglaNegocioException("Ya existe un cliente con el código único " + cliente.getCodigoUnico());
		}
		ClienteEntity clienteEntity = this.modelMapper.map(cliente, ClienteEntity.class);
		clienteEntity.setCreateAt(new Date());
		ClienteEntity objCLienteEntity = this.servicioAccesoBaseDatos.save(clienteEntity);
		ClienteDTO clienteDTO = this.modelMapper.map(objCLienteEntity, ClienteDTO.class);
		return clienteDTO;
	}

	@Override
	public ClienteDTO update(Integer id, ClienteDTO cliente) {
		ClienteEntity existente = this.servicioAccesoBaseDatos.findById(id);
		if (existente == null) {
			throw new ReglaNegocioException("El cliente con id " + id + " no existe");
		}
		if (!existente.getEmail().equalsIgnoreCase(cliente.getEmail()) 
				&& servicioAccesoBaseDatos.existsByEmail(cliente.getEmail())) {
			throw new ReglaNegocioException("Ya existe otro cliente con el correo " + cliente.getEmail());
		}
		ClienteEntity clienteEntity = this.modelMapper.map(cliente, ClienteEntity.class);
		ClienteEntity clienteEntityActualizado = this.servicioAccesoBaseDatos.update(id, clienteEntity);
		ClienteDTO clienteDTO = this.modelMapper.map(clienteEntityActualizado, ClienteDTO.class);
		return clienteDTO;
	}

	@Override
	public boolean delete(Integer id) {
		return this.servicioAccesoBaseDatos.delete(id);
	}

	@Override
	public boolean existsByCodigoUnico(String codigoUnico) {
		return servicioAccesoBaseDatos.existsByCodigoUnico(codigoUnico);
	}

	@Override
	public boolean existsByEmail(String email) {
		return servicioAccesoBaseDatos.existsByEmail(email);
	}
}
