package com.pontta.desafio.entity;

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
@Table(name = "Cliente")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Cliente extends AbstractEntity {

	@Column(name = "nome")
	@NotNull(message = "O nome é obrigatório")
	@Size(min = 3, max = 64, message = "O nome precisa ter entre 3 e 64 caracteres")
	private String nome;

	@Column(name = "telefone")
	@NotNull(message = "O telefone é obrigatório")
	@Size(min = 14, max = 16, message = "O telefone precisa ter entre 14 e 16 caracteres")
	private String telefone;

}
