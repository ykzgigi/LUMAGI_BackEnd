	package com.revisao.Controller;

	import java.util.List;

	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.http.HttpStatus;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.DeleteMapping;
	import org.springframework.web.bind.annotation.GetMapping;
	import org.springframework.web.bind.annotation.PathVariable;
	import org.springframework.web.bind.annotation.PostMapping;
	import org.springframework.web.bind.annotation.PutMapping;
	import org.springframework.web.bind.annotation.RequestBody;
	import org.springframework.web.bind.annotation.RequestMapping;
	import org.springframework.web.bind.annotation.RestController;

import com.revisao.Entity.Produto;
import com.revisao.Entity.Profissional;
	import com.revisao.Service.ProfissionalService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

    @Tag(name = "Profissionais", description = "API REST DE GERENCIAMENTO DE PROFISSIONAIS")
	@RestController
	@RequestMapping("/profissionais")
	public class ProfissionalController {

	    private final ProfissionalService profissionalService;

	    @Autowired
	    public ProfissionalController(ProfissionalService profissionalService) {
	        this.profissionalService = profissionalService;
	    }
	        
	        @Operation(summary = "Localiza todos os Profissionais")
	        @GetMapping
	        public ResponseEntity<List<Profissional>> getAllProfissionais() {
	            List<Profissional> profissionalList = profissionalService.getAllProfissionais();
	            return ResponseEntity.ok(profissionalList);
	        }

	        @Operation(summary = "Posta/Cria Profissional")
	        @PostMapping("/")
	        public ResponseEntity<Profissional> criarProfissional(@RequestBody @Valid Profissional profissional) {
	            Profissional criarProfissional = profissionalService.salvarProfissional(profissional);
	            return ResponseEntity.status(HttpStatus.CREATED).body(criarProfissional);
	        }

	        @Operation(summary = "Altera Profissional por ID")
	        @PutMapping("/{id}")
	        public ResponseEntity<Profissional> updateProfissional(@PathVariable Long id, @RequestBody @Valid Profissional profissional) {
	            Profissional updatedProfissional = profissionalService.updateProfissional(id, profissional);
	            if (updatedProfissional != null) {
	                return ResponseEntity.ok(updatedProfissional);
	            } else {
	                return ResponseEntity.notFound().build();
	            }
	        }
	        
	        @Operation(summary = "Busca Profissional por ID")
	        @GetMapping("/{id}")
	        public ResponseEntity<Profissional> buscaProfissionalControlId(@PathVariable Long id) {
	            Profissional profissional = profissionalService.getProfissionalById(id);
	            if (profissional != null) {
	                return ResponseEntity.ok(profissional);
	            } else {
	                return ResponseEntity.notFound().build();
	            }
	        }

	        @Operation(summary = "Deleta Profissional por ID")
	        @DeleteMapping("/{id}")
	        public ResponseEntity<Profissional> deleteProfissional(@PathVariable Long id) {
	            boolean deleted = profissionalService.deleteProfissional(id);
	            if (deleted) {
	                return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	            } else {
	                return ResponseEntity.notFound().build();
	            }
	        }
	    }
