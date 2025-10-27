package com.pontta.desafio.controller.base;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.pontta.desafio.service.base.BaseService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class BaseController<T, ID> {

	protected abstract BaseService<T, ID> getService();

	protected abstract String getEntityName();

	// criar find by id, findall, create, update, delete

	@GetMapping("/{id}")
	public Optional<T> findById(@PathVariable("id") ID id) {
		log.info("GET: {}/{}", getEntityName(), id);
		return getService().findById(id);
	}

	@GetMapping
	public Page<T> findAll(Pageable pageable) { // em caso de erro usar @RequestParam(name = "size", defaultValue = 10,
												// required = false) Integer size, @RequestParam(name = "page", required
												// = false) Integer page
		log.info("GET: {}", getEntityName());
		return getService().findAll(pageable);
	}

	@PostMapping
	public ResponseEntity<T> create(@Valid @RequestBody T entity) {
		log.info("POST: {}", getEntityName());
		return new ResponseEntity<T>(getService().create(entity), HttpStatus.CREATED);
	}

	@PutMapping("/{id}")
	public ResponseEntity<T> update(@PathVariable("id") ID id, @Valid @RequestBody T entity) {
		log.info("PUT: {}/{}", getEntityName(), id);
		return ResponseEntity.ok(getService().update(id, entity));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") ID id) {
		log.info("DELETE: {}/{}", getEntityName(), id);
		getService().delete(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
}
