package ece.edu.uce.com.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.Pedido;
import ece.edu.uce.com.pedidos.domain.repository.PedidoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class PedidoRepositoryImpl implements PedidoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Pedido pedido) {
        this.entityManager.persist(pedido);

    }

    @Override
    public Pedido read(Integer id) {

        return this.entityManager.find(Pedido.class, id);
    }

    @Override
    public void update(Pedido pedido) {
        this.entityManager.merge(pedido);
    }

    @Override
    public void delete(Integer id) {
        Pedido pedido = this.read(id);
        this.entityManager.remove(pedido);
    }

    // JPQL
    @Override
    public Optional<Pedido> readByNumber(String numero) {

        TypedQuery<Pedido> query = this.entityManager
                .createQuery("SELECT p FROM Pedido p WHERE p.numero = :numeroVariable", Pedido.class);
        query.setParameter("numeroVariable", numero);
        return Optional.ofNullable(query.getSingleResult());

    }

    // Native
    @Override
    public Optional<Pedido> readByNumberNative(String numero) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pedidos p WHERE p.pedd_numero = :numero",
                Pedido.class);

        myQuery.setParameter("numero", numero);

        return Optional.ofNullable((Pedido) myQuery.getSingleResult());
    }

    @Override
    public List<Pedido> readAllNative() {

        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM pedidos",
                Pedido.class);

        return myQuery.getResultList();

    }

    // Named

    @Override
    public Optional<Pedido> readByNumberNamed(String numero) {

        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorNumero", Pedido.class);
        miQuery.setParameter("numero", numero);
        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {

            pedido = miQuery.getResultList().get(0);

        }
        return Optional.ofNullable(pedido);

    }

    @Override
    public Optional<Pedido> readByProductNamed(String producto) {

        TypedQuery<Pedido> miQuery = this.entityManager.createNamedQuery("Pedido.buscarPorProducto", Pedido.class);
        miQuery.setParameter("producto", producto);
        Pedido pedido = null;
        if (!miQuery.getResultList().isEmpty()) {

            pedido = miQuery.getResultList().get(0);

        }
        return Optional.ofNullable(pedido);

    }

    // Named Native

    @Override
    public Optional<Pedido> readByNumberNamedNative(String numero) {

        TypedQuery<Pedido> myQuery = this.entityManager.createNamedQuery("Pedido.buscarPorNumeroNamedNative",
                Pedido.class);
        myQuery.setParameter("numero", numero);
        Pedido pedido = null;
        if (!myQuery.getResultList().isEmpty()) {
            pedido = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);

    }

    @Override
    public Optional<Pedido> readByProductNamedNative(String producto) {

        TypedQuery<Pedido> myQuery = this.entityManager.createNamedQuery("Pedido.buscarPorProductoNamedNative",
                Pedido.class);
        myQuery.setParameter("producto", producto);
        Pedido pedido = null;
        if (!myQuery.getResultList().isEmpty()) {
            pedido = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(pedido);

    }

}
