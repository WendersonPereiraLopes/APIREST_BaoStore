package com.lojabao.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lojabao.rest.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long>{
}
