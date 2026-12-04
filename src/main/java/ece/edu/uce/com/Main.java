package ece.edu.uce.com;

import java.util.List;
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

                // NAMED - PEDIDO
                Optional<Pedido> numeroNamed = this.pedidoService.buscarPorNumeroNamed("PED-001");
                if (numeroNamed.isPresent()) {
                        System.out.println("Pedido encontrado por numero: " + numeroNamed.get());
                } else {
                        System.out.println("Pedido no encontrado por numero");
                }

                Optional<Pedido> productoNamed = this.pedidoService.buscarPorProductoNamed("laptop");
                if (productoNamed.isPresent()) {
                        System.out.println("Pedido encontrado por producto: " + productoNamed.get());
                } else {
                        System.out.println("Pedido no encontrado por producto");
                }

                // NAMED - CLIENTE
                Optional<Cliente> correoNamed = this.clienteService.buscarPorCorreoNamed("ana.perez@gmail.com");
                if (correoNamed.isPresent()) {
                        System.out.println("Cliente encontrado por correo: " + correoNamed.get());
                } else {
                        System.out.println("Cliente no encontrado por correo");
                }

                Optional<Cliente> nombreClienteNamed = this.clienteService.buscarPorNombreNamed("Ana Perez");
                if (nombreClienteNamed.isPresent()) {
                        System.out.println("Cliente encontrado por nombre: " + nombreClienteNamed.get());
                } else {
                        System.out.println("Cliente no encontrado por nombre");
                }

                // NAMED - PRODUCTO
                Optional<Producto> nombreProductoNamed = this.productoService.buscarPorNombreNamed("Teclado");
                if (nombreProductoNamed.isPresent()) {
                        System.out.println("Producto encontrado por nombre: " + nombreProductoNamed.get());
                } else {
                        System.out.println("Producto no encontrado por nombre");
                }

                Optional<Producto> disponibleNamed = this.productoService.buscarPorDisponibleNamed(true);
                if (disponibleNamed.isPresent()) {
                        System.out.println("Producto encontrado por disponibilidad: " + disponibleNamed.get());
                } else {
                        System.out.println("Producto no encontrado por disponibilidad");
                }

                // NAMED - DETALLE_PEDIDO
                Optional<DetallePedido> cantidadNamed = this.detallePedidoService.buscarPorCantidadNamed(2);
                if (cantidadNamed.isPresent()) {
                        System.out.println("Detalle encontrado por cantidad: " + cantidadNamed.get());
                } else {
                        System.out.println("Detalle no encontrado por cantidad");
                }

                Optional<DetallePedido> subtotalNamed = this.detallePedidoService.buscarPorSubtotalNamed(20.0);
                if (subtotalNamed.isPresent()) {
                        System.out.println("Detalle encontrado por subtotal: " + subtotalNamed.get());
                } else {
                        System.out.println("Detalle no encontrado por subtotal");
                }

                // NAMED - ENVIO
                Optional<Envio> estadoEnvioNamed = this.envioService.buscarPorEstadoEnvioNamed("PENDIENTE");
                if (estadoEnvioNamed.isPresent()) {
                        System.out.println("Envio encontrado por estado: " + estadoEnvioNamed.get());
                } else {
                        System.out.println("Envio no encontrado por estado");
                }

                Optional<Envio> direccionNamed = this.envioService.buscarPorDireccionDestinoNamed("Quito");
                if (direccionNamed.isPresent()) {
                        System.out.println("Envio encontrado por direccion: " + direccionNamed.get());
                } else {
                        System.out.println("Envio no encontrado por direccion");
                }

                // NAMED - PAGO
                Optional<Pago> metodoPagoNamed = this.pagoService.buscarPorMetodoPagoNamed("TARJETA");
                if (metodoPagoNamed.isPresent()) {
                        System.out.println("Pago encontrado por metodo: " + metodoPagoNamed.get());
                } else {
                        System.out.println("Pago no encontrado por metodo");
                }

                Optional<Pago> estadoPagoNamed = this.pagoService.buscarPorEstadoNamed("PAGADO");
                if (estadoPagoNamed.isPresent()) {
                        System.out.println("Pago encontrado por estado: " + estadoPagoNamed.get());
                } else {
                        System.out.println("Pago no encontrado por estado");
                }

                return 0;
        }

        public static void main(String[] args) {
                Quarkus.run(Main.class, args);
        }

}