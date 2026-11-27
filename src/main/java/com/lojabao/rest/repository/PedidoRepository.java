package com.lojabao.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.lojabao.rest.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
