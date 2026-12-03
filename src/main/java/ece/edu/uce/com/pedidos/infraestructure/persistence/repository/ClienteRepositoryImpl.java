package ece.edu.uce.com.pedidos.infraestructure.persistence.repository;

import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.Cliente;
import ece.edu.uce.com.pedidos.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class ClienteRepositoryImpl implements ClienteRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Cliente cliente) {
        this.entityManager.persist(cliente);
    }

    @Override
    public Cliente read(Integer id) {
        return this.entityManager.find(Cliente.class, id);
    }

    @Override
    public void update(Cliente cliente) {
        this.entityManager.merge(cliente);
    }

    @Override
    public void delete(Integer id) {
        Cliente cliente = this.read(id);
        this.entityManager.remove(cliente);
    }

    // JPQL
    @Override
    public Optional<Cliente> readByCorreo(String correo) {
        TypedQuery<Cliente> query = this.entityManager
                .createQuery("SELECT c FROM Cliente c WHERE c.correo = :correoVariable", Cliente.class);
        query.setParameter("correoVariable", correo);
        return Optional.ofNullable(query.getSingleResult());
    }

}
