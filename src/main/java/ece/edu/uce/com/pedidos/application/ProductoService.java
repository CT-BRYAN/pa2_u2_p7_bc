package ece.edu.uce.com.pedidos.application;

import java.util.List;
import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.Producto;
import ece.edu.uce.com.pedidos.domain.repository.ProductoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProductoService {

    @Inject
    private ProductoRepository productoRepository;

    public void guardar(Producto producto) {
        this.productoRepository.create(producto);
    }

    public Producto buscarPorID(Integer id) {
        return this.productoRepository.read(id);
    }

    public void actualizar(Producto producto) {
        this.productoRepository.update(producto);
    }

    public void eliminar(Integer id) {
        this.productoRepository.delete(id);
    }

    public Optional<Producto> buscarPorNombre(String nombre) {
        return this.productoRepository.readByNombre(nombre);
    }

    public Optional<Producto> buscarPorNombreNative(String nombre) {
        return this.productoRepository.readByNombreNative(nombre);
    }

    public List<Producto> buscarTodoNative() {
        return this.productoRepository.readAllNative();
    }

    public Optional<Producto> buscarPorNombreNamed(String nombre) {
        return this.productoRepository.readByNombreNamed(nombre);
    }

    public Optional<Producto> buscarPorDisponibleNamed(Boolean disponible) {
        return this.productoRepository.readByDisponibleNamed(disponible);
    }

    public Optional<Producto> buscarPorNombreNamedNative(String nombre) {
        return this.productoRepository.readByNombreNamedNative(nombre);
    }

    public Optional<Producto> buscarPorDisponibleNamedNative(Boolean disponible) {
        return this.productoRepository.readByDisponibleNamedNative(disponible);
    }

}
