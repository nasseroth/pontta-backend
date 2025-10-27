package com.pontta.desafio.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pontta.desafio.controller.base.BaseController;
import com.pontta.desafio.entity.Produto;
import com.pontta.desafio.service.ProdutoService;
import com.pontta.desafio.service.base.BaseService;

import lombok.AllArgsConstructor;
import lombok.Getter;

@RestController
@RequestMapping("/api/produto")
@AllArgsConstructor
public class ProdutoController extends BaseController<Produto, Long> {
	
	@Getter
	private final ProdutoService produtoService;
	
	@Override
	protected BaseService<Produto, Long> getService() {
		return getProdutoService();
	}

	@Override
	protected String getEntityName() {
		return getService().getEntityName();
	}

}
