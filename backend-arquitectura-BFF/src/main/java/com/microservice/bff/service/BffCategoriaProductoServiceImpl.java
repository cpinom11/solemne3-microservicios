package com.microservice.bff.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.microservice.bff.client.IBffMicroServicio1Client;
import com.microservice.bff.dto.CategoriaProductoDTO;
import com.microservice.bff.interfaces.IBffCategoriaProductoService;

@Service
public class BffCategoriaProductoServiceImpl implements IBffCategoriaProductoService {

	@Autowired
	private IBffMicroServicio1Client microServicio1Client;

	@Override
	public ResponseEntity<List<CategoriaProductoDTO>> findAll() throws Exception {
		return microServicio1Client.findAll();
	}

	@Override
	public ResponseEntity<CategoriaProductoDTO> findById(long id) throws Exception {
		return microServicio1Client.findById(id);
	}

	@Override
	public ResponseEntity<CategoriaProductoDTO> create(CategoriaProductoDTO categoriaProductoDTO) throws Exception {
		return microServicio1Client.create(categoriaProductoDTO);
	}

	@Override
	public ResponseEntity<CategoriaProductoDTO> update(long id, CategoriaProductoDTO categoriaProductoDTO) throws Exception {
		return microServicio1Client.update(id, categoriaProductoDTO);
	}

	@Override
	public ResponseEntity<CategoriaProductoDTO> deleteById(long id) throws Exception {
		return microServicio1Client.deleteById(id);
	}
}