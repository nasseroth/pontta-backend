package com.pontta.desafio.service.base;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public abstract class BaseService<T, ID> {

	protected abstract JpaRepository<T, ID> getRepository();

	public abstract String getEntityName();

	@Transactional(readOnly = true)
	public Page<T> findAll(Pageable pageable) {
		log.info("findAll {}", getEntityName());
		return getRepository().findAll(pageable);
	}

	@Transactional(readOnly = true)
	public Optional<T> findById(ID id) {
		log.info("findById {}" + getEntityName());
		return getRepository().findById(id);
	}

	@Transactional
	public T create(T entity) {
		log.info("save {}", getEntityName());
		return getRepository().save(entity);
	}

	@Transactional
	public T update(ID id, T entity) {
		log.info("update {} id: {}", getEntityName(), id); // analisar melhor dps..
		return getRepository().save(entity);
	}

	@Transactional
	public void delete(ID id) {
		log.info("delete {} id {}", getEntityName(), id);
		getRepository().deleteById(id);
	}
}
