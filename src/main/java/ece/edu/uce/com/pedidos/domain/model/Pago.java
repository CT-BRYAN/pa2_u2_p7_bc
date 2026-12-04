package ece.edu.uce.com.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedNativeQueries;
import jakarta.persistence.NamedNativeQuery;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@NamedNativeQueries({
        @NamedNativeQuery(name = "Pago.buscarPorMetodoPagoNamedNative", query = "SELECT * FROM pagos pg WHERE pg.pago_metodo_pago=:metodoPago", resultClass = Pago.class),
        @NamedNativeQuery(name = "Pago.buscarPorEstadoNamedNative", query = "SELECT * FROM pagos pg WHERE pg.pago_estado=:estado", resultClass = Pago.class)
})

@NamedQueries({
        @NamedQuery(name = "Pago.buscarPorMetodoPago", query = "SELECT pg FROM Pago pg WHERE pg.metodoPago = :metodoPago"),
        @NamedQuery(name = "Pago.buscarPorEstado", query = "SELECT pg FROM Pago pg WHERE pg.estado = :estado")
})
@Entity
@Table(name = "pagos")
public class Pago {

    @Id
    @SequenceGenerator(name = "pago_seq", sequenceName = "pago_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "pago_seq")
    @Column(name = "pago_id")
    private Integer id;
    @Column(name = "pago_metodo_pago")
    private String metodoPago;
    @Column(name = "pago_monto")
    private Double monto;
    @Column(name = "pago_estado")
    private String estado;
    @Column(name = "pago_fecha_pago")
    private String fechaPago;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(String fechaPago) {
        this.fechaPago = fechaPago;
    }

    @Override
    public String toString() {
        return "Pago [id=" + id + ", metodoPago=" + metodoPago + ", monto=" + monto + ", estado=" + estado
                + ", fechaPago=" + fechaPago + "]";
    }

}
