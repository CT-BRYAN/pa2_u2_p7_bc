package ece.edu.uce.com.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.DetallePedido;
import ece.edu.uce.com.pedidos.domain.repository.DetallePedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class DetallePedidoRepositoryImpl implements DetallePedidoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(DetallePedido detallePedido) {
        this.entityManager.persist(detallePedido);
    }

    @Override
    public DetallePedido read(Integer id) {
        return this.entityManager.find(DetallePedido.class, id);
    }

    @Override
    public void update(DetallePedido detallePedido) {
        this.entityManager.merge(detallePedido);
    }

    @Override
    public void delete(Integer id) {
        DetallePedido detallePedido = this.read(id);
        this.entityManager.remove(detallePedido);
    }

    // JPQL
    @Override
    public Optional<DetallePedido> readByCantidad(Integer cantidad) {
        TypedQuery<DetallePedido> query = this.entityManager
                .createQuery("SELECT d FROM DetallePedido d WHERE d.cantidad = :cantidadVariable", DetallePedido.class);
        query.setParameter("cantidadVariable", cantidad);
        return Optional.ofNullable(query.getSingleResult());
    }

    // Native
    @Override
    public Optional<DetallePedido> readByCantidadNative(Integer cantidad) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM detalle_pedidos d WHERE d.dtpe_cantidad = :cantidad",
                DetallePedido.class);
        myQuery.setParameter("cantidad", cantidad);
        return Optional.ofNullable((DetallePedido) myQuery.getSingleResult());
    }

    @Override
    public List<DetallePedido> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM detalle_pedidos",
                DetallePedido.class);
        return myQuery.getResultList();
    }

    // Named
    @Override
    public Optional<DetallePedido> readByCantidadNamed(Integer cantidad) {
        TypedQuery<DetallePedido> miQuery = this.entityManager.createNamedQuery("DetallePedido.buscarPorCantidad",
                DetallePedido.class);
        miQuery.setParameter("cantidad", cantidad);
        DetallePedido detalle = null;
        if (!miQuery.getResultList().isEmpty()) {
            detalle = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(detalle);
    }

    @Override
    public Optional<DetallePedido> readBySubtotalNamed(Double subtotal) {
        TypedQuery<DetallePedido> miQuery = this.entityManager.createNamedQuery("DetallePedido.buscarPorSubtotal",
                DetallePedido.class);
        miQuery.setParameter("subtotal", subtotal);
        DetallePedido detalle = null;
        if (!miQuery.getResultList().isEmpty()) {
            detalle = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(detalle);
    }

    // Named Native
    @Override
    public Optional<DetallePedido> readByCantidadNamedNative(Integer cantidad) {
        TypedQuery<DetallePedido> myQuery = this.entityManager.createNamedQuery(
                "DetallePedido.buscarPorCantidadNamedNative",
                DetallePedido.class);
        myQuery.setParameter("cantidad", cantidad);
        DetallePedido detalle = null;
        if (!myQuery.getResultList().isEmpty()) {
            detalle = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(detalle);
    }

    @Override
    public Optional<DetallePedido> readBySubtotalNamedNative(Double subtotal) {
        TypedQuery<DetallePedido> myQuery = this.entityManager.createNamedQuery(
                "DetallePedido.buscarPorSubtotalNamedNative",
                DetallePedido.class);
        myQuery.setParameter("subtotal", subtotal);
        DetallePedido detalle = null;
        if (!myQuery.getResultList().isEmpty()) {
            detalle = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(detalle);
    }

}
