package ece.edu.uce.com.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.DetallePedido;

public interface DetallePedidoRepository {

    public void create(DetallePedido detallePedido);

    public DetallePedido read(Integer id);

    public void update(DetallePedido detallePedido);

    public void delete(Integer id);

    public Optional<DetallePedido> readByCantidad(Integer cantidad);

    // Native
    public Optional<DetallePedido> readByCantidadNative(Integer cantidad);

    public List<DetallePedido> readAllNative();

    // Named
    public Optional<DetallePedido> readByCantidadNamed(Integer cantidad);

    public Optional<DetallePedido> readBySubtotalNamed(Double subtotal);

    // Named Native
    public Optional<DetallePedido> readByCantidadNamedNative(Integer cantidad);

    public Optional<DetallePedido> readBySubtotalNamedNative(Double subtotal);
}
