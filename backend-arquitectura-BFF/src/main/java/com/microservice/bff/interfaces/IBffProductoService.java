package com.microservice.bff.interfaces;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.microservice.bff.dto.ProductoDTO;

public interface IBffProductoService {

	ResponseEntity<List<ProductoDTO>> findAll() throws Exception;

	ResponseEntity<ProductoDTO> create(ProductoDTO productoDTO) throws Exception;
}