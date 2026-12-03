package ec.edu.uce.pa.grupo.u2.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;

public interface PedidoRepository {

    // Create
    public void create(Pedido pedido);

    // Read por id
    public Optional<Pedido> read(Integer id);

    // Update
    public void update(Pedido pedido);

    // Delete
    public void delete(Integer id);

    public Optional<Pedido> readByNumber(String numero);

    public List<Pedido> readAll();

    // buscar por numero Native
    public Optional<Pedido> readByNumberNative(String numero);

    // buscar todos Native
    public List<Pedido> readAllNative();

    // busacra por numero Named
    public Optional<Pedido> readByNumberNamed(String numero);

    // buscar por producto named
    public Optional<Pedido> readByProductNamed(String producto);

    // buscar por numero Named Native
    public Optional<Pedido> readByNumberNamedNative(String numero);

    // buscar por producto Named Native
    public Optional<Pedido> readByProductNamedNative(String producto);

    // criteria qury

    public Optional<Pedido> readByNumberCriteria(String numero);

    public List<Pedido> readAllFiltros(String numero, String producto, Double precioMinimo);

}
