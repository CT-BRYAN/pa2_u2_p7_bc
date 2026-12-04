package ece.edu.uce.com.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.Cliente;
import ece.edu.uce.com.pedidos.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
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

    // Native
    @Override
    public Optional<Cliente> readByCorreoNative(String correo) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM clientes c WHERE c.clnt_correo = :correo",
                Cliente.class);
        myQuery.setParameter("correo", correo);
        return Optional.ofNullable((Cliente) myQuery.getSingleResult());
    }

    @Override
    public List<Cliente> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM clientes",
                Cliente.class);
        return myQuery.getResultList();
    }

    // Named
    @Override
    public Optional<Cliente> readByCorreoNamed(String correo) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery("Cliente.buscarPorCorreo", Cliente.class);
        miQuery.setParameter("correo", correo);
        Cliente cliente = null;
        if (!miQuery.getResultList().isEmpty()) {
            cliente = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByNombreNamed(String nombre) {
        TypedQuery<Cliente> miQuery = this.entityManager.createNamedQuery("Cliente.buscarPorNombre", Cliente.class);
        miQuery.setParameter("nombre", nombre);
        Cliente cliente = null;
        if (!miQuery.getResultList().isEmpty()) {
            cliente = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }

    // Named Native
    @Override
    public Optional<Cliente> readByCorreoNamedNative(String correo) {
        TypedQuery<Cliente> myQuery = this.entityManager.createNamedQuery("Cliente.buscarPorCorreoNamedNative",
                Cliente.class);
        myQuery.setParameter("correo", correo);
        Cliente cliente = null;
        if (!myQuery.getResultList().isEmpty()) {
            cliente = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }

    @Override
    public Optional<Cliente> readByNombreNamedNative(String nombre) {
        TypedQuery<Cliente> myQuery = this.entityManager.createNamedQuery("Cliente.buscarPorNombreNamedNative",
                Cliente.class);
        myQuery.setParameter("nombre", nombre);
        Cliente cliente = null;
        if (!myQuery.getResultList().isEmpty()) {
            cliente = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(cliente);
    }

}
