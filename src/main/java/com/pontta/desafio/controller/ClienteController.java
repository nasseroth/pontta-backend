package com.pontta.desafio.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pontta.desafio.controller.base.BaseController;
import com.pontta.desafio.entity.Cliente;
import com.pontta.desafio.service.ClienteService;
import com.pontta.desafio.service.base.BaseService;

import lombok.AllArgsConstructor;
import lombok.Getter;

@RestController
@RequestMapping("/api/cliente")
@AllArgsConstructor
public class ClienteController extends BaseController<Cliente, Long> {
	
	@Getter
	private final ClienteService clienteService;

	@Override
	protected BaseService<Cliente, Long> getService() {
		return getClienteService();
	}

	@Override
	protected String getEntityName() {
		return getService().getEntityName();
	}

}
