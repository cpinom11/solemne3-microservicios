package com.microservice.microservicio2.interfaces;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.microservice.microservicio2.dto.ProductoDTO;

public interface IProductoService {

	ResponseEntity<List<ProductoDTO>> findAll() throws Exception;

	ResponseEntity<ProductoDTO> findById(long id) throws Exception;

	ResponseEntity<ProductoDTO> create(ProductoDTO productoDTO) throws Exception;

	ResponseEntity<ProductoDTO> update(long id, ProductoDTO productoDTO) throws Exception;

	ResponseEntity<ProductoDTO> deleteById(long id) throws Exception;

}