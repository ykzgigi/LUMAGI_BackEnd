package com.revisao.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.revisao.Entity.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long>{

}
