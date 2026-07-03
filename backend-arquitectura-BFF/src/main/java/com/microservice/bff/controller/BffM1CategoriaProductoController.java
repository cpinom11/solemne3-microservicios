package com.microservice.bff.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.microservice.bff.dto.CategoriaProductoDTO;
import com.microservice.bff.interfaces.IBffCategoriaProductoService;

@RestController
@RequestMapping("/api/bff/microservicio1/CategoriaProducto")
public class BffM1CategoriaProductoController {

	@Autowired
	private IBffCategoriaProductoService categoriaProductoService;

	@GetMapping("/findAll")
	public ResponseEntity<?> findAll() {
		try {
			return categoriaProductoService.findAll();
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@GetMapping("/findById/{id}")
	public ResponseEntity<?> findById(@PathVariable long id) {
		try {
			return categoriaProductoService.findById(id);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@PostMapping("/create")
	public ResponseEntity<?> create(@RequestBody CategoriaProductoDTO categoriaProductoDTO) {
		try {
			return categoriaProductoService.create(categoriaProductoDTO);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<?> update(@PathVariable long id, @RequestBody CategoriaProductoDTO categoriaProductoDTO) {
		try {
			return categoriaProductoService.update(id, categoriaProductoDTO);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteById(@PathVariable long id) {
		try {
			return categoriaProductoService.deleteById(id);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
}