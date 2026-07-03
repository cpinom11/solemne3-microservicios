package com.microservice.bff.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.microservice.bff.client.IBffMicroServicio2Client;
import com.microservice.bff.dto.ProductoDTO;
import com.microservice.bff.interfaces.IBffProductoService;

@Service
public class BffProductoServiceImpl implements IBffProductoService {

	@Autowired
	private IBffMicroServicio2Client microServicio2Client;

	@Override
	public ResponseEntity<List<ProductoDTO>> findAll() throws Exception {
		return microServicio2Client.findAll();
	}

	@Override
	public ResponseEntity<ProductoDTO> create(ProductoDTO productoDTO) throws Exception {
		return microServicio2Client.create(productoDTO);
	}
}