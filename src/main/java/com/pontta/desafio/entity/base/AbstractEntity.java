package com.pontta.desafio.entity.base;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@MappedSuperclass
@AllArgsConstructor
@NoArgsConstructor
public abstract class AbstractEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	public Long id;

	@Column(name = "data_registro", updatable = false, nullable = false)
	public LocalDateTime dataRegistro;

	@Column(name = "data_atualizacao", nullable = false)
	public LocalDateTime dataAtualizacao;

	@PrePersist
	private void onPersist() {
		this.dataRegistro = LocalDateTime.now();
		this.dataAtualizacao = LocalDateTime.now();
	}

	@PreUpdate
	private void onUpdate() {
		this.dataAtualizacao = LocalDateTime.now();
	}

}
