package ec.edu.uce.pa.grupo.u2;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import ec.edu.uce.pa.grupo.u2.pedidos.application.PedidoService;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Pedido;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private PedidoService pedidoService;

    @Override
    public int run(String... args) throws Exception {

        /*Pedido pedidoUno = new Pedido();
        pedidoUno.setProducto("laptop");
        pedidoUno.setPrecio(100.0);
        pedidoUno.setFecha(LocalDateTime.now());
        pedidoUno.setNumero("PED-001");
        this.pedidoService.guardar(pedidoUno);*/

        Optional<Pedido> pedidoNumeroNamedNative = this.pedidoService.buscarPorNumeroNamedNative("PED-001");
        if (pedidoNumeroNamedNative.isPresent()) {
            System.out.println("Pedido encontrado por número : " + pedidoNumeroNamedNative.get());
        } else {
            System.out.println("Pedido no encontrado por número ");
        }

        Optional<Pedido> numeroNamed = this.pedidoService.buscarPorNumeroNamed("PED-0001");
        if (numeroNamed.isPresent()) {
            System.out.println("Pedido encontrado por numero: "
                    + numeroNamed.get());
        } else {
            System.out.println("Pedido no encontrado por numero");
        }

        Optional<Pedido> productoNamed = this.pedidoService.buscarPorProductoNamed("laptop");
        if (productoNamed.isPresent()) {
            System.out.println("Pedido encontrado por producto: "
                    + productoNamed.get());
        } else {
            System.out.println("Pedido no encontrado por producto");
        }
        return 0;

    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

}
