package ece.edu.uce.com.pedidos.domain.repository;

import java.util.List;
import java.util.Optional;

import ece.edu.uce.com.pedidos.domain.model.Producto;

public interface ProductoRepository {
    public void create(Producto producto);

    public Producto read(Integer id);

    public void update(Producto producto);

    public void delete(Integer id);

    public Optional<Producto> readByNombre(String nombre);

    // Native
    public Optional<Producto> readByNombreNative(String nombre);

    public List<Producto> readAllNative();

    // Named
    public Optional<Producto> readByNombreNamed(String nombre);

    public Optional<Producto> readByDisponibleNamed(Boolean disponible);

    // Named Native
    public Optional<Producto> readByNombreNamedNative(String nombre);

    public Optional<Producto> readByDisponibleNamedNative(Boolean disponible);

}
