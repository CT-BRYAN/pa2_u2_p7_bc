package ece.edu.uce.com.pedidos.application;

import java.util.List;
import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.Pedido;
import ece.edu.uce.com.pedidos.domain.repository.PedidoRepository;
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

    public Pedido buscarPorID(Integer id) {
        return this.pedidoRepository.read(id);
    }

    public void actualizar(Pedido pedido) {
        this.pedidoRepository.update(pedido);
    }

    public void eliminar(Integer id) {
        this.pedidoRepository.delete(id);
    }

    public Optional<Pedido> buscarPorNumero(String numero) {
        return this.pedidoRepository.readByNumber(numero);
    }

    public Optional<Pedido> buscarPorNumeroNative(String numero) {
        return this.pedidoRepository.readByNumberNative(numero);
    }

    public List<Pedido> buscarTodoNative() {

        return this.pedidoRepository.readAllNative();
    }

    public Optional<Pedido> buscarPorNumeroNamed(String numero) {
        return this.pedidoRepository.readByNumberNamed(numero);
    }

    public Optional<Pedido> buscarPorProductoNamed(String producto) {

        return this.pedidoRepository.readByProductNamed(producto);
    }

    public Optional<Pedido> buscarPorNumeroNamedNative(String numero) {
        return this.pedidoRepository.readByNumberNamedNative(numero);
    }

    public Optional<Pedido> buscarPorProductoNamedNative(String producto) {
        return this.pedidoRepository.readByProductNamedNative(producto);
    }

}
