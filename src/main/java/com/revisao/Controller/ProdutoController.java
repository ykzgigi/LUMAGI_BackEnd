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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.revisao.Entity.Produto;
import com.revisao.Entity.Profissional;
import com.revisao.Service.ProdutoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Produto", description = "API REST DE GERENCIAMENTO DE PRODUTOS")
	@RestController
	@RequestMapping("/produto")
	public class ProdutoController {
	
	

	    private final ProdutoService produtoService;

	    @Autowired
	    public ProdutoController(ProdutoService produtoService) {
	        this.produtoService = produtoService;
	    }
  	
	        
	        @Operation(summary = "Localiza todos os Produtos")
			@GetMapping
			public ResponseEntity<List<Produto>> getAllCliente() {
				List<Produto> produtoList = produtoService.getAllProdutos();
				return ResponseEntity.ok(produtoList);
			}
	 
	    
	    @Operation(summary = "Posta/Cria Produto")
		@PostMapping("/")
		public ResponseEntity<Produto> criarProduto(@RequestBody @Valid Produto produto) {
			Produto criarProduto = produtoService.salvarProduto(produto);
			return ResponseEntity.status(HttpStatus.CREATED).body(criarProduto);
		}
	    
	
	@Operation(summary = "Altera Produto por ID")
	@PutMapping("/{id}")
	public ResponseEntity<Produto> updateProduto(@PathVariable Long id, @RequestBody @Valid Produto produto) {
		Produto updatedProduto = produtoService.updateProduto(id, produto);
		if (updatedProduto != null) {
			return ResponseEntity.ok(updatedProduto);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@Operation(summary = "Busca Produto por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscaProdutoControlId(@PathVariable Long id) {
        Produto produto = produtoService.getProdutoById(id);
        if (produto != null) {
            return ResponseEntity.ok(produto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
		
		@Operation(summary = "Deleta Produto por ID")
		@DeleteMapping("/{id}")
		public ResponseEntity<Produto> deleteProduto(@PathVariable Long id) {
			boolean deleted = produtoService.deleteProduto(id);
			if (deleted) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
			} else {
				return ResponseEntity.notFound().build();
			}
	}
}
	


	        



