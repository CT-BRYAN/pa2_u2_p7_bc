package ece.edu.uce.com.pedidos.application;

import java.util.List;
import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.Pago;
import ece.edu.uce.com.pedidos.domain.repository.PagoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class PagoService {

    @Inject
    private PagoRepository pagoRepository;

    public void guardar(Pago pago) {
        this.pagoRepository.create(pago);
    }

    public Pago buscarPorID(Integer id) {
        return this.pagoRepository.read(id);
    }

    public void actualizar(Pago pago) {
        this.pagoRepository.update(pago);
    }

    public void eliminar(Integer id) {
        this.pagoRepository.delete(id);
    }

    public Optional<Pago> buscarPorMetodoPago(String metodoPago) {
        return this.pagoRepository.readByMetodoPago(metodoPago);
    }

    public Optional<Pago> buscarPorMetodoPagoNative(String metodoPago) {
        return this.pagoRepository.readByMetodoPagoNative(metodoPago);
    }

    public List<Pago> buscarTodoNative() {
        return this.pagoRepository.readAllNative();
    }

    public Optional<Pago> buscarPorMetodoPagoNamed(String metodoPago) {
        return this.pagoRepository.readByMetodoPagoNamed(metodoPago);
    }

    public Optional<Pago> buscarPorEstadoNamed(String estado) {
        return this.pagoRepository.readByEstadoNamed(estado);
    }

    public Optional<Pago> buscarPorMetodoPagoNamedNative(String metodoPago) {
        return this.pagoRepository.readByMetodoPagoNamedNative(metodoPago);
    }

    public Optional<Pago> buscarPorEstadoNamedNative(String estado) {
        return this.pagoRepository.readByEstadoNamedNative(estado);
    }

}
