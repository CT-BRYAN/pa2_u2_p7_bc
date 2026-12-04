package ec.edu.uce.pa.grupo.u2.pedidos.interceptor;

import ec.edu.uce.pa.grupo.u2.pedidos.domain.model.Auditoria;
import ec.edu.uce.pa.grupo.u2.pedidos.domain.repository.AuditoriaRepository;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@MedirTiempo
public class MedirTiempoInterceptor {

    @Inject
    AuditoriaRepository auditoriaRepository;

    @AroundInvoke
    public Object medirTiempo(InvocationContext context) throws Exception {

        long inicio = System.currentTimeMillis();

        Object resultado = context.proceed();

        long fin = System.currentTimeMillis();

        System.out.println(
                "Tiempo de ejecución del método "
                        + context.getMethod().getName()
                        + ": "
                        + (fin - inicio)
                        + " ms");

        // Crear registro de auditoría
        Auditoria auditoria = new Auditoria();

        auditoria.setNombreMetoido(null);
        context.getMethod().getName();
        auditoria.setTiermpoEjecucion(fin - inicio);

        auditoriaRepository.create(auditoria);

        return resultado;
    }
}
