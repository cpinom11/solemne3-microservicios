package com.microservice.microservicio2.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.microservice.microservicio2.dto.ProductoDTO;
import com.microservice.microservicio2.interfaces.IProductoService;

@RestController
@RequestMapping("/api/microservicio2/Producto")
public class ProductoController {

	private Logger logger = LoggerFactory.getLogger(ProductoController.class);

	@Autowired
	private IProductoService productoService;

	@GetMapping("/findAll")
	public ResponseEntity<?> findAll() {
		logger.info("Micro2 ProductoController /api/microservicio2/Producto/findAll");

		try {
			ResponseEntity<List<ProductoDTO>> productoDTOListResponse = productoService.findAll();

			if (productoDTOListResponse.getStatusCode() == HttpStatus.OK) {
				return productoDTOListResponse;
			} else {
				String error = "HttpStatus=" + productoDTOListResponse.getStatusCode() + " productoService.findAll";
				logger.error(error);
				throw new Exception(error);
			}

		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@GetMapping("/findById/{id}")
	public ResponseEntity<?> findById(@PathVariable long id) {
		logger.info("Micro2 ProductoController /api/microservicio2/Producto/findById/{id}");

		try {
			ResponseEntity<ProductoDTO> productoDTOResponse = productoService.findById(id);

			if (productoDTOResponse.getStatusCode() == HttpStatus.OK ||
				productoDTOResponse.getStatusCode() == HttpStatus.NO_CONTENT) {
				return productoDTOResponse;
			} else {
				String error = "HttpStatus=" + productoDTOResponse.getStatusCode() + " productoService.findById id=" + id;
				logger.error(error);
				throw new Exception(error);
			}

		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@PostMapping("/create")
	public ResponseEntity<?> create(@RequestBody ProductoDTO productoDTO) {
		logger.info("Micro2 ProductoController /api/microservicio2/Producto/create");

		try {
			ResponseEntity<ProductoDTO> productoDTOResponse = productoService.create(productoDTO);

			if (productoDTOResponse.getStatusCode() == HttpStatus.CREATED) {
				return productoDTOResponse;
			} else {
				String error = "HttpStatus=" + productoDTOResponse.getStatusCode() + " productoService.create";
				logger.error(error);
				throw new Exception(error);
			}

		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<?> update(@PathVariable long id, @RequestBody ProductoDTO productoDTO) {
		logger.info("Micro2 ProductoController /api/microservicio2/Producto/update/{id}");

		try {
			ResponseEntity<ProductoDTO> productoDTOResponse = productoService.update(id, productoDTO);

			if (productoDTOResponse.getStatusCode() == HttpStatus.OK) {
				return productoDTOResponse;
			} else {
				String error = "HttpStatus=" + productoDTOResponse.getStatusCode() + " productoService.update id=" + id;
				logger.error(error);
				throw new Exception(error);
			}

		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteById(@PathVariable long id) {
		logger.info("Micro2 ProductoController /api/microservicio2/Producto/delete/{id}");

		try {
			ResponseEntity<ProductoDTO> productoDTOResponse = productoService.deleteById(id);

			if (productoDTOResponse.getStatusCode() == HttpStatus.OK) {
				return productoDTOResponse;
			} else {
				String error = "HttpStatus=" + productoDTOResponse.getStatusCode() + " productoService.deleteById id=" + id;
				logger.error(error);
				throw new Exception(error);
			}

		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
}