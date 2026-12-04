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

                // PEDIDO (Native)
                Optional<Pedido> pedidoNumeroNative = this.pedidoService.buscarPorNumeroNative("PED-001");
                if (pedidoNumeroNative.isPresent()) {
                        System.out.println("Pedido nativo encontrado por numero:" + pedidoNumeroNative.get());
                } else {
                        System.out.println("Pedido nativo no encontrado");
                }
                List<Pedido> pedidosTodosNative = this.pedidoService.buscarTodoNative();
                System.out.println("Todos los pedidos (nativo):" + pedidosTodosNative);

                // CLIENTE (Native)
                Optional<Cliente> clienteCorreoNative = this.clienteService
                                .buscarPorCorreoNative("ana.perez@gmail.com");
                if (clienteCorreoNative.isPresent()) {
                        System.out.println("Cliente nativo encontrado por correo:" + clienteCorreoNative.get());
                } else {
                        System.out.println("Cliente nativo no encontrado");
                }
                List<Cliente> clientesTodosNative = this.clienteService.buscarTodoNative();
                System.out.println("Todos los clientes (nativo):" + clientesTodosNative);

                // PRODUCTO (Native)
                Optional<Producto> productoNombreNative = this.productoService.buscarPorNombreNative("Teclado");
                if (productoNombreNative.isPresent()) {
                        System.out.println("Producto nativo encontrado por nombre:" + productoNombreNative.get());
                } else {
                        System.out.println("Producto nativo no encontrado");
                }
                List<Producto> productosTodosNative = this.productoService.buscarTodoNative();
                System.out.println("Todos los productos (nativo):" + productosTodosNative);

                // DETALLE_PEDIDO (Native)
                Optional<DetallePedido> detalleCantidadNative = this.detallePedidoService.buscarPorCantidadNative(2);
                if (detalleCantidadNative.isPresent()) {
                        System.out.println("Detalle nativo encontrado por cantidad:" + detalleCantidadNative.get());
                } else {
                        System.out.println("Detalle nativo no encontrado");
                }
                List<DetallePedido> detallesTodosNative = this.detallePedidoService.buscarTodoNative();
                System.out.println("Todos los detalles (nativo):" + detallesTodosNative);

                // ENVIO (Native)
                Optional<Envio> envioEstadoNative = this.envioService.buscarPorEstadoEnvioNative("PENDIENTE");
                if (envioEstadoNative.isPresent()) {
                        System.out.println("Envio nativo encontrado por estado:" + envioEstadoNative.get());
                } else {
                        System.out.println("Envio nativo no encontrado");
                }
                List<Envio> enviosTodosNative = this.envioService.buscarTodoNative();
                System.out.println("Todos los envios (nativo):" + enviosTodosNative);

                // PAGO (Native)
                Optional<Pago> pagoMetodoNative = this.pagoService.buscarPorMetodoPagoNative("TARJETA");
                if (pagoMetodoNative.isPresent()) {
                        System.out.println("Pago nativo encontrado por metodo:" + pagoMetodoNative.get());
                } else {
                        System.out.println("Pago nativo no encontrado");
                }
                List<Pago> pagosTodosNative = this.pagoService.buscarTodoNative();
                System.out.println("Todos los pagos (nativo):" + pagosTodosNative);
                return 0;
        }

        public static void main(String[] args) {
                Quarkus.run(Main.class, args);
        }

}