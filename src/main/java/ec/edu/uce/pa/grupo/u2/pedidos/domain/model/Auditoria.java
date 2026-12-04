package ec.edu.uce.pa.grupo.u2.pedidos.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Table(name = "auditorias")
@Entity
public class Auditoria {

    @Id
    @SequenceGenerator(name = "audi_seq", sequenceName = "audi_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "audi_seq")
    @Column(name = "audi_id")
    private Integer id;
    @Column(name = "audi_nombre_metodo")

    private String nombreMetoido;
    @Column(name = "audi_tiempo_ejecucion")

    private Long tiermpoEjecucion;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreMetoido() {
        return nombreMetoido;
    }

    public void setNombreMetoido(String nombreMetoido) {
        this.nombreMetoido = nombreMetoido;
    }

    public Long getTiermpoEjecucion() {
        return tiermpoEjecucion;
    }

    public void setTiermpoEjecucion(Long tiermpoEjecucion) {
        this.tiermpoEjecucion = tiermpoEjecucion;
    }

}
