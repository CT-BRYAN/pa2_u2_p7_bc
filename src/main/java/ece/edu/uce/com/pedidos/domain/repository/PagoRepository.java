package ece.edu.uce.com.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.Pago;

public interface PagoRepository {

    public void create(Pago pago);

    public Pago read(Integer id);

    public void update(Pago pago);

    public void delete(Integer id);

    public Optional<Pago> readByMetodoPago(String metodoPago);

    // Native
    public Optional<Pago> readByMetodoPagoNative(String metodoPago);

    public List<Pago> readAllNative();

    // Named
    public Optional<Pago> readByMetodoPagoNamed(String metodoPago);

    public Optional<Pago> readByEstadoNamed(String estado);

    // Named Native
    public Optional<Pago> readByMetodoPagoNamedNative(String metodoPago);

    public Optional<Pago> readByEstadoNamedNative(String estado);

}
