package ece.edu.uce.com.pedidos.domain.repository;

import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.DetallePedido;

public interface DetallePedidoRepository {

    public void create(DetallePedido detallePedido);

    public DetallePedido read(Integer id);

    public void update(DetallePedido detallePedido);

    public void delete(Integer id);

    public Optional<DetallePedido> readByCantidad(Integer cantidad);
}
