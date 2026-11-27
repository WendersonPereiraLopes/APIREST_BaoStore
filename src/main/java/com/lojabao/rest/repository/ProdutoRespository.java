package com.lojabao.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lojabao.rest.model.Produto;

public interface ProdutoRespository extends JpaRepository<Produto, Long> {

}
