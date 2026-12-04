package ece.edu.uce.com.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.Pago;
import ece.edu.uce.com.pedidos.domain.repository.PagoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class PagoRepositoryImpl implements PagoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Pago pago) {
        this.entityManager.persist(pago);
    }

    @Override
    public Pago read(Integer id) {
        return this.entityManager.find(Pago.class, id);
    }

    @Override
    public void update(Pago pago) {
        this.entityManager.merge(pago);
    }

    @Override
    public void delete(Integer id) {
        Pago pago = this.read(id);
        this.entityManager.remove(pago);
    }

    // JPQL
    @Override
    public Optional<Pago> readByMetodoPago(String metodoPago) {
        TypedQuery<Pago> query = this.entityManager
                .createQuery("SELECT pg FROM Pago pg WHERE pg.metodoPago = :metodoVariable", Pago.class);
        query.setParameter("metodoVariable", metodoPago);
        return Optional.ofNullable(query.getSingleResult());
    }

    // Native
    @Override
    public Optional<Pago> readByMetodoPagoNative(String metodoPago) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pagos pg WHERE pg.pago_metodo_pago = :metodoPago",
                Pago.class);
        myQuery.setParameter("metodoPago", metodoPago);
        return Optional.ofNullable((Pago) myQuery.getSingleResult());
    }

    @Override
    public List<Pago> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pagos",
                Pago.class);
        return myQuery.getResultList();
    }

    // Named
    @Override
    public Optional<Pago> readByMetodoPagoNamed(String metodoPago) {
        TypedQuery<Pago> miQuery = this.entityManager.createNamedQuery("Pago.buscarPorMetodoPago", Pago.class);
        miQuery.setParameter("metodoPago", metodoPago);
        Pago pago = null;
        if (!miQuery.getResultList().isEmpty()) {
            pago = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pago);
    }

    @Override
    public Optional<Pago> readByEstadoNamed(String estado) {
        TypedQuery<Pago> miQuery = this.entityManager.createNamedQuery("Pago.buscarPorEstado", Pago.class);
        miQuery.setParameter("estado", estado);
        Pago pago = null;
        if (!miQuery.getResultList().isEmpty()) {
            pago = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pago);
    }

    // Named Native
    @Override
    public Optional<Pago> readByMetodoPagoNamedNative(String metodoPago) {
        TypedQuery<Pago> myQuery = this.entityManager.createNamedQuery("Pago.buscarPorMetodoPagoNamedNative",
                Pago.class);
        myQuery.setParameter("metodoPago", metodoPago);
        Pago pago = null;
        if (!myQuery.getResultList().isEmpty()) {
            pago = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pago);
    }

    @Override
    public Optional<Pago> readByEstadoNamedNative(String estado) {
        TypedQuery<Pago> myQuery = this.entityManager.createNamedQuery("Pago.buscarPorEstadoNamedNative",
                Pago.class);
        myQuery.setParameter("estado", estado);
        Pago pago = null;
        if (!myQuery.getResultList().isEmpty()) {
            pago = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pago);
    }

}
