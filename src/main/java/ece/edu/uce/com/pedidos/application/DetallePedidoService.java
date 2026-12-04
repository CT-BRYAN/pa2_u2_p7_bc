package ece.edu.uce.com.pedidos.application;

import java.util.List;
import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.DetallePedido;
import ece.edu.uce.com.pedidos.domain.repository.DetallePedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class DetallePedidoService {

    @Inject
    private DetallePedidoRepository detallePedidoRepository;

    public void guardar(DetallePedido detallePedido) {
        this.detallePedidoRepository.create(detallePedido);
    }

    public DetallePedido buscarPorID(Integer id) {
        return this.detallePedidoRepository.read(id);
    }

    public void actualizar(DetallePedido detallePedido) {
        this.detallePedidoRepository.update(detallePedido);
    }

    public void eliminar(Integer id) {
        this.detallePedidoRepository.delete(id);
    }

    public Optional<DetallePedido> buscarPorCantidad(Integer cantidad) {
        return this.detallePedidoRepository.readByCantidad(cantidad);
    }

    public Optional<DetallePedido> buscarPorCantidadNative(Integer cantidad) {
        return this.detallePedidoRepository.readByCantidadNative(cantidad);
    }

    public List<DetallePedido> buscarTodoNative() {
        return this.detallePedidoRepository.readAllNative();
    }

    public Optional<DetallePedido> buscarPorCantidadNamed(Integer cantidad) {
        return this.detallePedidoRepository.readByCantidadNamed(cantidad);
    }

    public Optional<DetallePedido> buscarPorSubtotalNamed(Double subtotal) {
        return this.detallePedidoRepository.readBySubtotalNamed(subtotal);
    }

    public Optional<DetallePedido> buscarPorCantidadNamedNative(Integer cantidad) {
        return this.detallePedidoRepository.readByCantidadNamedNative(cantidad);
    }

    public Optional<DetallePedido> buscarPorSubtotalNamedNative(Double subtotal) {
        return this.detallePedidoRepository.readBySubtotalNamedNative(subtotal);
    }

}
