package ece.edu.uce.com.pedidos.infraestructure.persistence.repository;

import java.util.List;
import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.Envio;
import ece.edu.uce.com.pedidos.domain.repository.EnvioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class EnvioRepositoryImpl implements EnvioRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Envio envio) {
        this.entityManager.persist(envio);
    }

    @Override
    public Envio read(Integer id) {
        return this.entityManager.find(Envio.class, id);
    }

    @Override
    public void update(Envio envio) {
        this.entityManager.merge(envio);
    }

    @Override
    public void delete(Integer id) {
        Envio envio = this.read(id);
        this.entityManager.remove(envio);
    }

    // JPQL
    @Override
    public Optional<Envio> readByEstadoEnvio(String estadoEnvio) {
        TypedQuery<Envio> query = this.entityManager
                .createQuery("SELECT e FROM Envio e WHERE e.estadoEnvio = :estadoVariable", Envio.class);
        query.setParameter("estadoVariable", estadoEnvio);
        return Optional.ofNullable(query.getSingleResult());
    }

    // Native
    @Override
    public Optional<Envio> readByEstadoEnvioNative(String estadoEnvio) {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM envios e WHERE e.envi_estado_envio = :estadoEnvio",
                Envio.class);
        myQuery.setParameter("estadoEnvio", estadoEnvio);
        return Optional.ofNullable((Envio) myQuery.getSingleResult());
    }

    @Override
    public List<Envio> readAllNative() {
        Query myQuery = this.entityManager.createNativeQuery(
                "SELECT * FROM envios",
                Envio.class);
        return myQuery.getResultList();
    }

    // Named
    @Override
    public Optional<Envio> readByEstadoEnvioNamed(String estadoEnvio) {
        TypedQuery<Envio> miQuery = this.entityManager.createNamedQuery("Envio.buscarPorEstadoEnvio", Envio.class);
        miQuery.setParameter("estadoEnvio", estadoEnvio);
        Envio envio = null;
        if (!miQuery.getResultList().isEmpty()) {
            envio = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(envio);
    }

    @Override
    public Optional<Envio> readByDireccionDestinoNamed(String direccionDestino) {
        TypedQuery<Envio> miQuery = this.entityManager.createNamedQuery("Envio.buscarPorDireccionDestino", Envio.class);
        miQuery.setParameter("direccionDestino", direccionDestino);
        Envio envio = null;
        if (!miQuery.getResultList().isEmpty()) {
            envio = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(envio);
    }

    // Named Native
    @Override
    public Optional<Envio> readByEstadoEnvioNamedNative(String estadoEnvio) {
        TypedQuery<Envio> myQuery = this.entityManager.createNamedQuery("Envio.buscarPorEstadoEnvioNamedNative",
                Envio.class);
        myQuery.setParameter("estadoEnvio", estadoEnvio);
        Envio envio = null;
        if (!myQuery.getResultList().isEmpty()) {
            envio = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(envio);
    }

    @Override
    public Optional<Envio> readByDireccionDestinoNamedNative(String direccionDestino) {
        TypedQuery<Envio> myQuery = this.entityManager.createNamedQuery("Envio.buscarPorDireccionDestinoNamedNative",
                Envio.class);
        myQuery.setParameter("direccionDestino", direccionDestino);
        Envio envio = null;
        if (!myQuery.getResultList().isEmpty()) {
            envio = myQuery.getResultList().get(0);
        }
        return Optional.ofNullable(envio);
    }
}
