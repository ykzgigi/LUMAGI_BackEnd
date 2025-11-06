package com.revisao.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
	@NoArgsConstructor
	@Data
	@Entity
	@Table(name = "Produto")
	public class Produto {

		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id_prod;
		private String nome;
		private String tipo_pele;
		private String uso;
		private String fragrancia;
		private String finalidade;
		private String composicao_principal;
		private String area_aplicacao;


	}

