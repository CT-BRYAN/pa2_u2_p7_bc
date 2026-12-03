package ece.edu.uce.com;

import java.time.LocalDateTime;

import ece.edu.uce.com.pedidos.application.ClienteService;
import ece.edu.uce.com.pedidos.application.DetallePedidoService;
import ece.edu.uce.com.pedidos.application.EnvioService;
import ece.edu.uce.com.pedidos.application.PagoService;
import ece.edu.uce.com.pedidos.application.PedidoService;
import ece.edu.uce.com.pedidos.application.ProductoService;
import ece.edu.uce.com.pedidos.domain.model.Cliente;
import ece.edu.uce.com.pedidos.domain.model.DetallePedido;
import ece.edu.uce.com.pedidos.domain.model.Envio;
import ece.edu.uce.com.pedidos.domain.model.Pago;
import ece.edu.uce.com.pedidos.domain.model.Pedido;
import ece.edu.uce.com.pedidos.domain.model.Producto;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    @Inject
    private ClienteService clienteService;

    @Inject
    private ProductoService productoService;

    @Inject
    private DetallePedidoService detallePedidoService;

    @Inject
    private EnvioService envioService;

    @Inject
    private PagoService pagoService;

    @Override
    public int run(String... args) throws Exception {

        // 1. PEDIDO (Create, Read, Update, Delete)
        Pedido pedido = new Pedido();
        pedido.setProducto("Producto 01");
        pedido.setPrecio(10.0);
        pedido.setFecha(LocalDateTime.now());

        this.pedidoService.guardar(pedido);
        System.out.println("Pedido creado con ID: " + pedido.getId());

        Pedido pedidoBuscado = this.pedidoService.buscarPorID(pedido.getId());
        System.out.println("Pedido leído: " + pedidoBuscado.getProducto() + " - $" + pedidoBuscado.getPrecio());

        pedidoBuscado.setProducto("Producto 01 Actualizado");
        pedidoBuscado.setPrecio(15.5);
        this.pedidoService.actualizar(pedidoBuscado);
        Pedido pedidoActualizado = this.pedidoService.buscarPorID(pedido.getId());
        System.out.println(
                "Pedido actualizado: " + pedidoActualizado.getProducto() + " - $" + pedidoActualizado.getPrecio());

        this.pedidoService.eliminar(pedido.getId());
        System.out.println("Pedido eliminado. Buscar tras borrar: " + this.pedidoService.buscarPorID(pedido.getId()));

        // 2. CLIENTE (Create, Read, Update, Delete)
        Cliente cliente = new Cliente();
        cliente.setNombre("Ana Perez");
        cliente.setCorreo("ana.perez@gmail.com");
        cliente.setTelefono("0993454028");
        cliente.setDireccion("Quito");

        this.clienteService.guardar(cliente);
        Cliente clienteBuscado = this.clienteService.buscarPorID(cliente.getId());
        System.out.println("Cliente leído: " + clienteBuscado.getNombre());

        clienteBuscado.setDireccion("Guayaquil");
        clienteBuscado.setTelefono("0988888888");
        this.clienteService.actualizar(clienteBuscado);
        System.out.println("Cliente actualizado: " + this.clienteService.buscarPorID(cliente.getId()).getDireccion());

        this.clienteService.eliminar(cliente.getId());
        System.out
                .println("Cliente eliminado. Buscar tras borrar: " + this.clienteService.buscarPorID(cliente.getId()));

        // 3. PRODUCTO (Create, Read, Update, Delete)
        Producto producto = new Producto();
        producto.setNombre("Teclado");
        producto.setDescripcion("Teclado mecanico");
        producto.setStock(25);
        producto.setDisponible(true);

        this.productoService.guardar(producto);
        Producto productoBuscado = this.productoService.buscarPorID(producto.getId());
        System.out.println(
                "Producto leído: " + productoBuscado.getNombre() + " (Stock: " + productoBuscado.getStock() + ")");

        productoBuscado.setStock(18);
        productoBuscado.setDisponible(false);
        this.productoService.actualizar(productoBuscado);
        System.out.println(
                "Producto actualizado. Stock: " + this.productoService.buscarPorID(producto.getId()).getStock());

        this.productoService.eliminar(producto.getId());
        System.out.println(
                "Producto eliminado. Buscar tras borrar: " + this.productoService.buscarPorID(producto.getId()));

        // 4. DETALLE_PEDIDO (Create, Read, Update, Delete)
        DetallePedido detalle = new DetallePedido();
        detalle.setCantidad(2);
        detalle.setPrecioUnitario(10.0);
        detalle.setDescuento(0.0);
        detalle.setSubtotal(20.0);

        this.detallePedidoService.guardar(detalle);
        DetallePedido detalleBuscado = this.detallePedidoService.buscarPorID(detalle.getId());
        System.out.println("Detalle leído. Subtotal: " + detalleBuscado.getSubtotal());

        detalleBuscado.setCantidad(3);
        detalleBuscado.setSubtotal(30.0);
        this.detallePedidoService.actualizar(detalleBuscado);
        System.out.println("Detalle actualizado. Subtotal: "
                + this.detallePedidoService.buscarPorID(detalle.getId()).getSubtotal());

        this.detallePedidoService.eliminar(detalle.getId());
        System.out.println(
                "Detalle eliminado. Buscar tras borrar: " + this.detallePedidoService.buscarPorID(detalle.getId()));

        // 5. ENVIO (Create, Read, Update, Delete)
        Envio envio = new Envio();
        envio.setDireccionDestino("Quito");
        envio.setEstadoEnvio("PENDIENTE");
        envio.setCostoEnvio(5.0);
        envio.setFechaEstimadaEntrega("2026-12-06");

        this.envioService.guardar(envio);
        Envio envioBuscado = this.envioService.buscarPorID(envio.getId());
        System.out.println("Envío leído. Estado: " + envioBuscado.getEstadoEnvio());

        envioBuscado.setEstadoEnvio("ENVIADO");
        envioBuscado.setCostoEnvio(7.5);
        this.envioService.actualizar(envioBuscado);
        System.out
                .println("Envío actualizado. Estado: " + this.envioService.buscarPorID(envio.getId()).getEstadoEnvio());

        this.envioService.eliminar(envio.getId());
        System.out.println("Envío eliminado. Buscar tras borrar: " + this.envioService.buscarPorID(envio.getId()));

        // 6. PAGO (Create, Read, Update, Delete)
        Pago pago = new Pago();
        pago.setMetodoPago("TARJETA");
        pago.setMonto(25.0);
        pago.setEstado("PENDIENTE");
        pago.setFechaPago("2026-12-03");

        this.pagoService.guardar(pago);
        Pago pagoBuscado = this.pagoService.buscarPorID(pago.getId());
        System.out.println("Pago leído. Estado: " + pagoBuscado.getEstado());

        pagoBuscado.setEstado("PAGADO");
        pagoBuscado.setMonto(30.0);
        this.pagoService.actualizar(pagoBuscado);
        System.out.println("Pago actualizado. Estado: " + this.pagoService.buscarPorID(pago.getId()).getEstado());

        this.pagoService.eliminar(pago.getId());
        System.out.println("Pago eliminado. Buscar tras borrar: " + this.pagoService.buscarPorID(pago.getId()));

        return 0;
    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

}