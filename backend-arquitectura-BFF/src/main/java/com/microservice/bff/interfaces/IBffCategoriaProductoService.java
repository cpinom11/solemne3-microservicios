package com.microservice.bff.interfaces;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.microservice.bff.dto.CategoriaProductoDTO;

public interface IBffCategoriaProductoService {

	ResponseEntity<List<CategoriaProductoDTO>> findAll() throws Exception;

	ResponseEntity<CategoriaProductoDTO> findById(long id) throws Exception;

	ResponseEntity<CategoriaProductoDTO> create(CategoriaProductoDTO categoriaProductoDTO) throws Exception;

	ResponseEntity<CategoriaProductoDTO> update(long id, CategoriaProductoDTO categoriaProductoDTO) throws Exception;

	ResponseEntity<CategoriaProductoDTO> deleteById(long id) throws Exception;
}