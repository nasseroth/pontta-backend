package com.pontta.desafio.entity;

import java.math.BigDecimal;

import com.pontta.desafio.entity.base.AbstractEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Produto")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Produto extends AbstractEntity {

	@Column(name = "nome")
	@NotNull(message = "O nome é obrigatório")
	@Size(min = 3, max = 64, message = "O nome precisa ter entre 3 e 64 caracteres")
	private String nome;

	@Column(name = "preco", precision = 16, scale = 2)
	@NotNull(message = "O preço é obrigatório")
	private BigDecimal preco;

	@Column(name = "estoque")
	@NotNull(message = "O estoque é obrigatório")
	private Integer estoque;
}
