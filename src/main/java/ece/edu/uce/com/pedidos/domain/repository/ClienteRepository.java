package ece.edu.uce.com.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.Cliente;

public interface ClienteRepository {

    public void create(Cliente cliente);

    public Cliente read(Integer id);

    public void update(Cliente cliente);

    public void delete(Integer id);

    public Optional<Cliente> readByCorreo(String correo);

    // Native
    public Optional<Cliente> readByCorreoNative(String correo);

    public List<Cliente> readAllNative();

    // Named
    public Optional<Cliente> readByCorreoNamed(String correo);

    public Optional<Cliente> readByNombreNamed(String nombre);

    // Named Native
    public Optional<Cliente> readByCorreoNamedNative(String correo);

    public Optional<Cliente> readByNombreNamedNative(String nombre);

}
