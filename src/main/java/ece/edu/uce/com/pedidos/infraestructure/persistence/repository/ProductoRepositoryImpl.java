package ece.edu.uce.com.pedidos.infraestructure.persistence.repository;

import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.Producto;
import ece.edu.uce.com.pedidos.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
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

}
