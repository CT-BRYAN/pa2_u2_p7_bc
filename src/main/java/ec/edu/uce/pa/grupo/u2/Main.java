package ec.edu.uce.pa.grupo.u2;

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

        Optional<Pedido> readByNumberNamed = this.pedidoService.readByNumberNamed("PED-0001");
        if (readByNumberNamed.isPresent()) {
            System.out.println("Pedido encontrado  "
                    + readByNumberNamed.get());
        } else {
            System.out.println("Pedido no encontrado p");
        }

        Optional<Pedido> readByProductNamed = this.pedidoService.readByProductNamed("PED-0001");
        if (readByProductNamed.isPresent()) {
            System.out.println("Producto encontrado : "
                    + readByProductNamed.get());
        } else {
            System.out.println("Producto no encontrado ");

        }

        Optional<Pedido> pedidoByNumber = this.pedidoService.buscarPorNumeroNative("PED-0001");
        if (pedidoByNumber.isPresent()) {
            System.out.println("Pedido encontrado : "
                    + pedidoByNumber.get());
        } else {
            System.out.println("Pedido no encontrado ");

        }

        Optional<Pedido> pedidoByProduct = this.pedidoService.buscarPorProductoNamedNative("PED-0001");
        if (pedidoByProduct.isPresent()) {
            System.out.println("Producto encontrado : "
                    + pedidoByProduct.get());
        } else {
            System.out.println("Producto no encontrado ");

        }

        return 0;

    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

}
