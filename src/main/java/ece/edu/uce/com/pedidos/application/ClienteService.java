package ece.edu.uce.com.pedidos.application;

import java.util.List;
import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.Cliente;
import ece.edu.uce.com.pedidos.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteService {

    @Inject
    private ClienteRepository clienteRepository;

    public void guardar(Cliente cliente) {
        this.clienteRepository.create(cliente);
    }

    public Cliente buscarPorID(Integer id) {
        return this.clienteRepository.read(id);
    }

    public void actualizar(Cliente cliente) {
        this.clienteRepository.update(cliente);
    }

    public void eliminar(Integer id) {
        this.clienteRepository.delete(id);
    }

    public Optional<Cliente> buscarPorCorreo(String correo) {
        return this.clienteRepository.readByCorreo(correo);
    }

    public Optional<Cliente> buscarPorCorreoNative(String correo) {
        return this.clienteRepository.readByCorreoNative(correo);
    }

    public List<Cliente> buscarTodoNative() {
        return this.clienteRepository.readAllNative();
    }

    public Optional<Cliente> buscarPorCorreoNamed(String correo) {
        return this.clienteRepository.readByCorreoNamed(correo);
    }

    public Optional<Cliente> buscarPorNombreNamed(String nombre) {
        return this.clienteRepository.readByNombreNamed(nombre);
    }

    public Optional<Cliente> buscarPorCorreoNamedNative(String correo) {
        return this.clienteRepository.readByCorreoNamedNative(correo);
    }

    public Optional<Cliente> buscarPorNombreNamedNative(String nombre) {
        return this.clienteRepository.readByNombreNamedNative(nombre);
    }
}
