package ece.edu.uce.com.pedidos.application;

import java.util.List;
import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.Envio;
import ece.edu.uce.com.pedidos.domain.repository.EnvioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EnvioService {

    @Inject
    private EnvioRepository envioRepository;

    public void guardar(Envio envio) {
        this.envioRepository.create(envio);
    }

    public Envio buscarPorID(Integer id) {
        return this.envioRepository.read(id);
    }

    public void actualizar(Envio envio) {
        this.envioRepository.update(envio);
    }

    public void eliminar(Integer id) {
        this.envioRepository.delete(id);
    }

    public Optional<Envio> buscarPorEstadoEnvio(String estadoEnvio) {
        return this.envioRepository.readByEstadoEnvio(estadoEnvio);
    }

    public Optional<Envio> buscarPorEstadoEnvioNative(String estadoEnvio) {
        return this.envioRepository.readByEstadoEnvioNative(estadoEnvio);
    }

    public List<Envio> buscarTodoNative() {
        return this.envioRepository.readAllNative();
    }

    public Optional<Envio> buscarPorEstadoEnvioNamed(String estadoEnvio) {
        return this.envioRepository.readByEstadoEnvioNamed(estadoEnvio);
    }

    public Optional<Envio> buscarPorDireccionDestinoNamed(String direccionDestino) {
        return this.envioRepository.readByDireccionDestinoNamed(direccionDestino);
    }

    public Optional<Envio> buscarPorEstadoEnvioNamedNative(String estadoEnvio) {
        return this.envioRepository.readByEstadoEnvioNamedNative(estadoEnvio);
    }

    public Optional<Envio> buscarPorDireccionDestinoNamedNative(String direccionDestino) {
        return this.envioRepository.readByDireccionDestinoNamedNative(direccionDestino);
    }

}