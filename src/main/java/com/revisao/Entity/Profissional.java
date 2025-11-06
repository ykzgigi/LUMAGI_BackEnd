package com.revisao.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
	@NoArgsConstructor
	@Data
	@Entity
	@Table(name = "Profissionais")
	public class Profissional {

		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Long id_prof;
		private String nome;
		private String cpf;
		private String contato;
		
		
		@ManyToOne
	    @JoinColumn(name = "id_prod", nullable = false) 
	    private Produto produto;
	}

