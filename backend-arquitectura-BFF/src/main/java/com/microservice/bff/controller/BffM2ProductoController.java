package com.microservice.bff.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.microservice.bff.dto.ProductoDTO;
import com.microservice.bff.interfaces.IBffProductoService;

@RestController
@RequestMapping("/api/bff/microservicio2/Producto")
public class BffM2ProductoController {

	@Autowired
	private IBffProductoService productoService;

	@GetMapping("/findAll")
	public ResponseEntity<?> findAll() {
		try {
			return productoService.findAll();
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@PostMapping("/create")
	public ResponseEntity<?> create(@RequestBody ProductoDTO productoDTO) {
		try {
			return productoService.create(productoDTO);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
}