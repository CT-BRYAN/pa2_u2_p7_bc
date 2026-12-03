package ece.edu.uce.com.pedidos.infraestructure.persistence.repository;

import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.Envio;
import ece.edu.uce.com.pedidos.domain.repository.EnvioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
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

}
