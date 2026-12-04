package ec.edu.uce.pa.grupo.u2.pedidos.application;

import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.PedidoRepository;
import ec.edu.uce.pa.grupo.u2.pedidos.interceptor.MedirTiempo;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PedidoService {

    @Inject
    private PedidoRepository pedidoRepository;

    public void guardar(Pedido pedido) {
        this.pedidoRepository.create(pedido);
    }

    public Optional<Pedido> buscarPorID(Integer id) {
        return this.pedidoRepository.read(id);
    }

    public Optional<Pedido> buscarPorNumero(String numero) {
        return this.pedidoRepository.readByNumber(numero);
    }

    public List<Pedido> readAll() {

        return this.pedidoRepository.readAll();
    }

    public void actualizar(Pedido pedido) {
        this.pedidoRepository.update(pedido);
    }

    public void eliminar(Integer id) {
        this.pedidoRepository.delete(id);
    }

    // Native
    public Optional<Pedido> buscarPorNumeroNative(String numero) {
        return this.pedidoRepository.readByNumberNative(numero);
    }

    public List<Pedido> buscarTodoNative() {

        return this.pedidoRepository.readAllNative();
    }

    // Named
    @MedirTiempo
    public Optional<Pedido> buscarPorNumeroNamed(String numero) {
        return this.pedidoRepository.readByNumberNamed(numero);
    }

    @MedirTiempo
    public Optional<Pedido> buscarPorProductoNamed(String producto) {

        return this.pedidoRepository.readByProductNamed(producto);
    }

    // Named Native
    @MedirTiempo
    public Optional<Pedido> buscarPorNumeroNamedNative(String numero) {
        return this.pedidoRepository.readByNumberNamedNative(numero);
    }

    public Optional<Pedido> buscarPorProductoNamedNative(String producto) {
        return this.pedidoRepository.readByProductNamedNative(producto);
    }

    // criteria

    public Optional<Pedido> buscarPorNumeroCriteria(String numeroParametro) {
        return this.pedidoRepository.readByNumberCriteria(numeroParametro);
    }

    public List<Pedido> buscarTodosFiltros(String numero, String producto, Double precioMinimo) {
        return this.pedidoRepository.readAllFiltros(numero, producto, precioMinimo);
    }

}
