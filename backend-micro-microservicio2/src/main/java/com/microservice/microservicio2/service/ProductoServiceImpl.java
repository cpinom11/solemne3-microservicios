package com.microservice.microservicio2.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.microservice.microservicio2.client.IMicroServicio1Client;
import com.microservice.microservicio2.dto.CategoriaProductoDTO;
import com.microservice.microservicio2.dto.ProductoDTO;
import com.microservice.microservicio2.entity.ProductoEntity;
import com.microservice.microservicio2.interfaces.IProductoMapper;
import com.microservice.microservicio2.interfaces.IProductoService;
import com.microservice.microservicio2.repository.IProductoRepository;

@Service
public class ProductoServiceImpl implements IProductoService {

	private Logger logger = LoggerFactory.getLogger(ProductoServiceImpl.class);

	@Autowired
	private IProductoRepository productoRepository;

	@Autowired
	private IProductoMapper productoMapper;

	@Autowired
	private IMicroServicio1Client microServicio1Client;

	@Override
	public ResponseEntity<List<ProductoDTO>> findAll() throws Exception {
		logger.info("Micro2 ProductoServiceImpl findAll");
		try {
			List<ProductoEntity> productoEntityList = productoRepository.findAll();
			List<ProductoDTO> productoDTOList = productoMapper.toListDTO(productoEntityList);
			return ResponseEntity.status(HttpStatus.OK).body(productoDTOList);
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<ProductoDTO> findById(long id) throws Exception {
		logger.info("Micro2 ProductoServiceImpl findById");
		try {
			Optional<ProductoEntity> optionalProductoEntity = productoRepository.findById(id);
			ProductoEntity productoEntity = optionalProductoEntity.orElse(null);

			if (productoEntity != null) {
				ProductoDTO productoDTO = productoMapper.entity2DTO(productoEntity);
				return ResponseEntity.status(HttpStatus.OK).body(productoDTO);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
			}

		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<ProductoDTO> create(ProductoDTO productoDTO) throws Exception {
		logger.info("Micro2 ProductoServiceImpl create");

		try {
			ResponseEntity<CategoriaProductoDTO> categoriaResponse =
					microServicio1Client.findById(productoDTO.getIdCategoria());

			if (categoriaResponse.getStatusCode() != HttpStatus.OK || categoriaResponse.getBody() == null) {
				String error = "La categoria con id=" + productoDTO.getIdCategoria() + " no existe";
				logger.error(error);
				throw new Exception(error);
			}

			ProductoEntity productoEntity2Save = productoMapper.dTO2Entity(productoDTO);
			ProductoEntity productoEntitySaved = productoRepository.save(productoEntity2Save);
			ProductoDTO productoDTOSaved = productoMapper.entity2DTO(productoEntitySaved);

			return ResponseEntity.status(HttpStatus.CREATED).body(productoDTOSaved);

		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<ProductoDTO> update(long id, ProductoDTO productoDTO) throws Exception {
		logger.info("Micro2 ProductoServiceImpl update");

		try {
			Optional<ProductoEntity> optionalProductoEntity = productoRepository.findById(id);
			ProductoEntity productoEntity = optionalProductoEntity.orElse(null);

			if (productoEntity != null) {
				productoDTO.setId(id);
				ProductoEntity productoEntity2Save = productoMapper.dTO2Entity(productoDTO);
				ProductoEntity productoEntitySaved = productoRepository.save(productoEntity2Save);
				ProductoDTO productoDTOSaved = productoMapper.entity2DTO(productoEntitySaved);

				return ResponseEntity.status(HttpStatus.OK).body(productoDTOSaved);
			} else {
				String error = "productoRepository.findById id=" + id + " no encontrado";
				logger.error(error);
				throw new Exception(error);
			}

		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<ProductoDTO> deleteById(long id) throws Exception {
		logger.info("Micro2 ProductoServiceImpl deleteById");

		try {
			Optional<ProductoEntity> optionalProductoEntity = productoRepository.findById(id);
			ProductoEntity productoEntity = optionalProductoEntity.orElse(null);

			if (productoEntity != null) {
				productoRepository.deleteById(id);
				ProductoDTO productoDTODeleted = productoMapper.entity2DTO(productoEntity);

				return ResponseEntity.status(HttpStatus.OK).body(productoDTODeleted);
			} else {
				String error = "productoRepository.findById id=" + id + " no encontrado";
				logger.error(error);
				throw new Exception(error);
			}

		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}
}