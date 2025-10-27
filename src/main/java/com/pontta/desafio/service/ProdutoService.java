package com.pontta.desafio.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.pontta.desafio.entity.Produto;
import com.pontta.desafio.repository.ProdutoRepository;
import com.pontta.desafio.service.base.BaseService;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Service
@AllArgsConstructor
public class ProdutoService extends BaseService<Produto, Long> {
	
	@Getter
	private final ProdutoRepository ProdutoRepository;

	@Override
	protected JpaRepository<Produto, Long> getRepository() {
		return getProdutoRepository();
	}

	@Override
	public String getEntityName() {
		return "produto";
	}

}
