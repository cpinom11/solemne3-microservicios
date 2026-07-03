package com.microservice.bff.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.microservice.bff.dto.ProductoDTO;

@FeignClient(name = "microservicio2")
public interface IBffMicroServicio2Client {

	String PATH = "/api/microservicio2/Producto";

	@GetMapping(PATH + "/findAll")
	ResponseEntity<List<ProductoDTO>> findAll();

	@PostMapping(PATH + "/create")
	ResponseEntity<ProductoDTO> create(@RequestBody ProductoDTO productoDTO);
}