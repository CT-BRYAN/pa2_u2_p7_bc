package ece.edu.uce.com.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.Producto;
import ece.edu.uce.com.pedidos.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class ProductoRepositoryImpl implements ProductoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Producto producto) {
        this.entityManager.persist(producto);
    }

    @Override
    public Producto read(Integer id) {
        return this.entityManager.find(Producto.class, id);
    }

    @Override
    public void update(Producto producto) {
        this.entityManager.merge(producto);
    }

    @Override
    public void delete(Integer id) {
        Producto producto = this.read(id);
        this.entityManager.remove(producto);
    }

    // JPQL
    @Override
    public Optional<Producto> readByNombre(String nombre) {
        TypedQuery<Producto> query = this.entityManager
                .createQuery("SELECT pr FROM Producto pr WHERE pr.nombre = :nombreVariable", Producto.class);
        query.setParameter("nombreVariable", nombre);
        return Optional.ofNullable(query.getSingleResult());
    }

    // Native
    @Override
    public Optional<Producto> readByNombreNative(String nombre) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM productos pr WHERE pr.prod_nombre = :nombre",
                Producto.class);
        myQuery.setParameter("nombre", nombre);
        return Optional.ofNullable((Producto) myQuery.getSingleResult());
    }

    @Override
    public List<Producto> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM productos",
                Producto.class);
        return myQuery.getResultList();
    }

    // Named
    @Override
    public Optional<Producto> readByNombreNamed(String nombre) {
        TypedQuery<Producto> miQuery = this.entityManager.createNamedQuery("Producto.buscarPorNombre", Producto.class);
        miQuery.setParameter("nombre", nombre);
        Producto producto = null;
        if (!miQuery.getResultList().isEmpty()) {
            producto = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByDisponibleNamed(Boolean disponible) {
        TypedQuery<Producto> miQuery = this.entityManager.createNamedQuery("Producto.buscarPorDisponible",
                Producto.class);
        miQuery.setParameter("disponible", disponible);
        Producto producto = null;
        if (!miQuery.getResultList().isEmpty()) {
            producto = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    // Named Native
    @Override
    public Optional<Producto> readByNombreNamedNative(String nombre) {
        TypedQuery<Producto> myQuery = this.entityManager.createNamedQuery("Producto.buscarPorNombreNamedNative",
                Producto.class);
        myQuery.setParameter("nombre", nombre);
        Producto producto = null;
        if (!myQuery.getResultList().isEmpty()) {
            producto = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

    @Override
    public Optional<Producto> readByDisponibleNamedNative(Boolean disponible) {
        TypedQuery<Producto> myQuery = this.entityManager.createNamedQuery("Producto.buscarPorDisponibleNamedNative",
                Producto.class);
        myQuery.setParameter("disponible", disponible);
        Producto producto = null;
        if (!myQuery.getResultList().isEmpty()) {
            producto = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(producto);
    }

}
