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
        @NamedNativeQuery(name = "Envio.buscarPorEstadoEnvioNamedNative", query = "SELECT * FROM envios e WHERE e.envi_estado_envio=:estadoEnvio", resultClass = Envio.class),
        @NamedNativeQuery(name = "Envio.buscarPorDireccionDestinoNamedNative", query = "SELECT * FROM envios e WHERE e.envi_direccion_destino=:direccionDestino", resultClass = Envio.class)
})

@NamedQueries({
        @NamedQuery(name = "Envio.buscarPorEstadoEnvio", query = "SELECT e FROM Envio e WHERE e.estadoEnvio = :estadoEnvio"),
        @NamedQuery(name = "Envio.buscarPorDireccionDestino", query = "SELECT e FROM Envio e WHERE e.direccionDestino = :direccionDestino")
})
@Entity
@Table(name = "envios")
public class Envio {

    @Id
    @SequenceGenerator(name = "envio_seq", sequenceName = "envio_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "envio_seq")
    @Column(name = "envi_id")
    private Integer id;
    @Column(name = "envi_direccion_destino")
    private String direccionDestino;
    @Column(name = "envi_estado_envio")
    private String estadoEnvio;
    @Column(name = "envi_costo_envio")
    private Double costoEnvio;
    @Column(name = "envi_fecha_entrega")
    private String fechaEstimadaEntrega;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDireccionDestino() {
        return direccionDestino;
    }

    public void setDireccionDestino(String direccionDestino) {
        this.direccionDestino = direccionDestino;
    }

    public String getEstadoEnvio() {
        return estadoEnvio;
    }

    public void setEstadoEnvio(String estadoEnvio) {
        this.estadoEnvio = estadoEnvio;
    }

    public Double getCostoEnvio() {
        return costoEnvio;
    }

    public void setCostoEnvio(Double costoEnvio) {
        this.costoEnvio = costoEnvio;
    }

    public String getFechaEstimadaEntrega() {
        return fechaEstimadaEntrega;
    }

    public void setFechaEstimadaEntrega(String fechaEstimadaEntrega) {
        this.fechaEstimadaEntrega = fechaEstimadaEntrega;
    }

    @Override
    public String toString() {
        return "Envio [id=" + id + ", direccionDestino=" + direccionDestino + ", estadoEnvio=" + estadoEnvio
                + ", costoEnvio=" + costoEnvio + ", fechaEstimadaEntrega=" + fechaEstimadaEntrega + "]";
    }

}
