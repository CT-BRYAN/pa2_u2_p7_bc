package ece.edu.uce.com;

import java.time.LocalDateTime;
import java.util.Optional;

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

                Pedido pedido = new Pedido();
                pedido.setNumero("PED-001");
                pedido.setProducto("TV");
                pedido.setPrecio(10.0);
                pedido.setFecha(LocalDateTime.now());
                this.pedidoService.guardar(pedido);

                Cliente cliente = new Cliente();
                cliente.setNombre("Ana Perez");
                cliente.setCorreo("ana.perez@gmail.com");
                cliente.setTelefono("0993454028");
                cliente.setDireccion("Quito");
                this.clienteService.guardar(cliente);

                Producto producto = new Producto();
                producto.setNombre("Teclado");
                producto.setDescripcion("Teclado mecanico");
                producto.setStock(25);
                producto.setDisponible(true);
                this.productoService.guardar(producto);

                DetallePedido detalle = new DetallePedido();
                detalle.setCantidad(2);
                detalle.setPrecioUnitario(10.0);
                detalle.setDescuento(0.0);
                detalle.setSubtotal(20.0);
                this.detallePedidoService.guardar(detalle);

                Envio envio = new Envio();
                envio.setDireccionDestino("Quito");
                envio.setEstadoEnvio("PENDIENTE");
                envio.setCostoEnvio(5.0);
                envio.setFechaEstimadaEntrega("2026-12-10");
                this.envioService.guardar(envio);

                Pago pago = new Pago();
                pago.setMetodoPago("TARJETA");
                pago.setMonto(25.0);
                pago.setEstado("PAGADO");
                pago.setFechaPago("2026-12-03");
                this.pagoService.guardar(pago);

                // JPQL - PEDIDO
                Optional<Pedido> pedidoNumero = this.pedidoService.buscarPorNumero("PED-001");
                if (pedidoNumero.isPresent()) {
                        System.out.println("Pedido encontrado por numero:" + pedidoNumero.get());
                } else {
                        System.out.println("Pedido no encontrado");
                }

                // JPQL - CLIENTE
                Optional<Cliente> clienteCorreo = this.clienteService.buscarPorCorreo("ana.perez@gmail.com");
                if (clienteCorreo.isPresent()) {
                        System.out.println("Cliente encontrado por correo: " + clienteCorreo.get());
                } else {
                        System.out.println("Cliente no encontrado");
                }

                // JPQL - PRODUCTO
                Optional<Producto> productoNombre = this.productoService.buscarPorNombre("Teclado");
                if (productoNombre.isPresent()) {
                        System.out.println("Producto encontrado por nombre: " + productoNombre.get());
                } else {
                        System.out.println("Producto no encontrado");
                }

                // JPQL - DETALLE_PEDIDO
                Optional<DetallePedido> detalleCantidad = this.detallePedidoService.buscarPorCantidad(2);
                if (detalleCantidad.isPresent()) {
                        System.out.println("Detalle encontrado por cantidad: " + detalleCantidad.get());
                } else {
                        System.out.println("Detalle no encontrado");
                }

                // JPQL - ENVIO
                Optional<Envio> envioEstado = this.envioService.buscarPorEstadoEnvio("PENDIENTE");
                if (envioEstado.isPresent()) {
                        System.out.println("Envío encontrado por estado: " + envioEstado.get());
                } else {
                        System.out.println("Envío no encontrado");
                }

                // JPQL - PAGO
                Optional<Pago> pagoMetodo = this.pagoService.buscarPorMetodoPago("TARJETA");
                if (pagoMetodo.isPresent()) {
                        System.out.println("Pago encontrado por método: " + pagoMetodo.get());
                } else {
                        System.out.println("Pago no encontrado");
                }
                return 0;
        }

        public static void main(String[] args) {
                Quarkus.run(Main.class, args);
        }

}