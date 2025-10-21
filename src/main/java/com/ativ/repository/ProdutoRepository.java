package com.ativ.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ativ.entidade.Produto;

public interface ProdutoRepository extends JpaRepository <Produto, Long>{

}
