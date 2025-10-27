package com.pontta.desafio.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.pontta.desafio.entity.Cliente;
import com.pontta.desafio.repository.ClienteRepository;
import com.pontta.desafio.service.base.BaseService;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Service
@AllArgsConstructor
public class ClienteService extends BaseService<Cliente, Long> {
	
	@Getter
	private final ClienteRepository clienteRepository;

	@Override
	protected JpaRepository<Cliente, Long> getRepository() {
		return getClienteRepository();
	}

	@Override
	public String getEntityName() {
		return "cliente";
	}

}
