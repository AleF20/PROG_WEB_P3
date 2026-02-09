package com.espe.restaurant.model;
import java.math.BigDecimal;
import java.time.LocalDateTime;
public class Orden {

    private Long idOrden;
    private LocalDateTime fechaHora;
    private BigDecimal total;
    private Long idMesero;
    private Long idMesa;

    public Orden() {
    }

    public Orden(Long idOrden, LocalDateTime fechaHora, BigDecimal total, Long idMesero, Long idMesa) {
        this.idOrden = idOrden;
        this.fechaHora = fechaHora;
        this.total = total;
        this.idMesero = idMesero;
        this.idMesa = idMesa;
    }

    public Long getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(Long idOrden) {
        this.idOrden = idOrden;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public Long getIdMesa() {
        return idMesa;
    }

    public void setIdMesa(Long idMesa) {
        this.idMesa = idMesa;
    }

    public Long getIdMesero() {
        return idMesero;
    }

    public void setIdMesero(Long idMesero) {
        this.idMesero = idMesero;
    }
}
