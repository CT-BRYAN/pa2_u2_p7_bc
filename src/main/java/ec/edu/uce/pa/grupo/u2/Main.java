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

        // criteria

        Optional<Pedido> pedidoNumeroCriteria = this.pedidoService.buscarPorNumeroCriteria("PED-001");

        if (pedidoNumeroCriteria.isPresent()) {
            System.out.println("Pedido encontrado por número criteria: "
                    + pedidoNumeroCriteria.get());
        } else {
            System.out.println("Pedido no encontrado por número criteria");
        }

        List<Pedido> pedidosFiltros = this.pedidoService.buscarTodosFiltros(
                "PED-001",
                null,
                100.0);

        if (!pedidosFiltros.isEmpty()) {
            System.out.println("Pedidos encontrados mediante filtros:");

            pedidosFiltros.forEach(pedido -> System.out.println(pedido));

        } else {
            System.out.println("No se encontraron pedidos con los filtros especificados.");
        }

        return 0;

    }

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

}
