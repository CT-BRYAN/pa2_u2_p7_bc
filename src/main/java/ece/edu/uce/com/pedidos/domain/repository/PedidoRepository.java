package ece.edu.uce.com.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.Pedido;

public interface PedidoRepository {

    // Create
    public void create(Pedido pedido);

    // Read por id
    public Pedido read(Integer id);

    // Update
    public void update(Pedido pedido);

    // Delete
    public void delete(Integer id);

    public Optional<Pedido> readByNumber(String numero);

    // Native
    public Optional<Pedido> readByNumberNative(String numero);

    public List<Pedido> readAllNative();

    // Named
    public Optional<Pedido> readByNumberNamed(String numero);

    public Optional<Pedido> readByProductNamed(String producto);

    // Named Native
    public Optional<Pedido> readByNumberNamedNative(String numero);

    public Optional<Pedido> readByProductNamedNative(String producto);

}
