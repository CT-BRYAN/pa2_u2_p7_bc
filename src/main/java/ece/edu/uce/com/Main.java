package ece.edu.uce.com;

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

                // NAMED NATIVE - PEDIDO
                Optional<Pedido> pedidoNumeroNamedNative = this.pedidoService.buscarPorNumeroNamedNative("PED-001");
                if (pedidoNumeroNamedNative.isPresent()) {
                        System.out.println("Pedido encontrado por número : " + pedidoNumeroNamedNative.get());
                } else {
                        System.out.println("Pedido no encontrado por número ");
                }

                Optional<Pedido> pedidoProductoNamedNative = this.pedidoService.buscarPorProductoNamedNative("laptop");
                if (pedidoProductoNamedNative.isPresent()) {
                        System.out.println("Pedido encontrado por producto: " + pedidoProductoNamedNative.get());
                } else {
                        System.out.println("Pedido no encontrado por producto ");
                }

                // NAMED NATIVE - CLIENTE
                Optional<Cliente> clienteCorreoNamedNative = this.clienteService
                                .buscarPorCorreoNamedNative("ana.perez@gmail.com");
                if (clienteCorreoNamedNative.isPresent()) {
                        System.out.println("Cliente encontrado por correo: " + clienteCorreoNamedNative.get());
                } else {
                        System.out.println("Cliente no encontrado por correo");
                }

                Optional<Cliente> clienteNombreNamedNative = this.clienteService
                                .buscarPorNombreNamedNative("Ana Perez");
                if (clienteNombreNamedNative.isPresent()) {
                        System.out.println("Cliente encontrado por nombre: " + clienteNombreNamedNative.get());
                } else {
                        System.out.println("Cliente no encontrado por nombre");
                }

                // NAMED NATIVE - PRODUCTO
                Optional<Producto> productoNombreNamedNative = this.productoService
                                .buscarPorNombreNamedNative("Teclado");
                if (productoNombreNamedNative.isPresent()) {
                        System.out.println("Producto encontrado por nombre: " + productoNombreNamedNative.get());
                } else {
                        System.out.println("Producto no encontrado por nombre");
                }

                Optional<Producto> productoDisponibleNamedNative = this.productoService
                                .buscarPorDisponibleNamedNative(true);
                if (productoDisponibleNamedNative.isPresent()) {
                        System.out.println("Producto encontrado por disponibilidad: "
                                        + productoDisponibleNamedNative.get());
                } else {
                        System.out.println("Producto no encontrado por disponibilidad");
                }

                // NAMED NATIVE - DETALLE_PEDIDO
                Optional<DetallePedido> detalleCantidadNamedNative = this.detallePedidoService
                                .buscarPorCantidadNamedNative(2);
                if (detalleCantidadNamedNative.isPresent()) {
                        System.out.println("Detalle encontrado por cantidad: " + detalleCantidadNamedNative.get());
                } else {
                        System.out.println("Detalle no encontrado por cantidad");
                }

                Optional<DetallePedido> detalleSubtotalNamedNative = this.detallePedidoService
                                .buscarPorSubtotalNamedNative(20.0);
                if (detalleSubtotalNamedNative.isPresent()) {
                        System.out.println("Detalle encontrado por subtotal: " + detalleSubtotalNamedNative.get());
                } else {
                        System.out.println("Detalle no encontrado por subtotal");
                }

                // NAMED NATIVE - ENVIO
                Optional<Envio> envioEstadoNamedNative = this.envioService.buscarPorEstadoEnvioNamedNative("PENDIENTE");
                if (envioEstadoNamedNative.isPresent()) {
                        System.out.println("Envio encontrado por estado: " + envioEstadoNamedNative.get());
                } else {
                        System.out.println("Envio no encontrado por estado");
                }

                Optional<Envio> envioDireccionNamedNative = this.envioService
                                .buscarPorDireccionDestinoNamedNative("Quito");
                if (envioDireccionNamedNative.isPresent()) {
                        System.out.println("Envio encontrado por direccion: " + envioDireccionNamedNative.get());
                } else {
                        System.out.println("Envio no encontrado por direccion");
                }

                // NAMED NATIVE - PAGO
                Optional<Pago> pagoMetodoNamedNative = this.pagoService.buscarPorMetodoPagoNamedNative("TARJETA");
                if (pagoMetodoNamedNative.isPresent()) {
                        System.out.println("Pago encontrado por metodo: " + pagoMetodoNamedNative.get());
                } else {
                        System.out.println("Pago no encontrado por metodo");
                }

                Optional<Pago> pagoEstadoNamedNative = this.pagoService.buscarPorEstadoNamedNative("PAGADO");
                if (pagoEstadoNamedNative.isPresent()) {
                        System.out.println("Pago encontrado por estado: " + pagoEstadoNamedNative.get());
                } else {
                        System.out.println("Pago no encontrado por estado");
                }

                return 0;
        }

        public static void main(String[] args) {
                Quarkus.run(Main.class, args);
        }

}