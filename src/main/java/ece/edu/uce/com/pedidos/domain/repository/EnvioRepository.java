package ece.edu.uce.com.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.Envio;

public interface EnvioRepository {
    public void create(Envio envio);

    public Envio read(Integer id);

    public void update(Envio envio);

    public void delete(Integer id);

    public Optional<Envio> readByEstadoEnvio(String estadoEnvio);

    // Native
    public Optional<Envio> readByEstadoEnvioNative(String estadoEnvio);

    public List<Envio> readAllNative();

    // Named
    public Optional<Envio> readByEstadoEnvioNamed(String estadoEnvio);

    public Optional<Envio> readByDireccionDestinoNamed(String direccionDestino);

    // Named Native
    public Optional<Envio> readByEstadoEnvioNamedNative(String estadoEnvio);

    public Optional<Envio> readByDireccionDestinoNamedNative(String direccionDestino);
}
