package main.java.com_tup_programacion3.entities;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Pedido extends Base {
    private Estado estado;
    private Double total = 0.0;
    private Formapago formapago;
    private Set<DetallePedido> detalles = new HashSet<>();

    public Pedido(){};
    public Pedido(Estado estado, FormaPago formaPago){
        super();
        this.estado = estado;
        this.formaPago = formaPago;
    };

    public void addDetallePedido(int cantidad, Producto producto){
        DetallePedido nuevoDetalle = new DetallePedido(cantidad, producto);
        this.detalles.add(nuevoDetalle);
        calcularTotal();
    }
    public void calcularTotal(){
        Double acumuladorTotal = 0.0;
        for (DetallePedido detalle:detalles){
            acumuladorTotal += detalle.getSubtotal();
        }
        this.total=acumuladorTotal;
    }
    @Override
    public String toString(){
        return "Pedido{"+
                "estado="+ estado +
                ", total="+ total +
                ", formaPago=" + formaPago +
                ", detalles=" + detalles +
                "}";
    }
    @Override
    public boolean equals(Object o){
        if (o == null || getClass() != o.getClass()) return false;
        if(!super.equals(o)) return false;
        Pedido pedido = (Pedido) o;
        return estado == pedido.estado && Objects.equals(total, pedido.total) && formapago ==
    }
    @Override
    public int HashCode(){
        return Objects.hash(super.hashCode(), estado, total, formaPago, detalles);
    }
    public Estado getEstado(){
        return estado;
    }
    public void setEstado(Estado estado){
        this.estado=estado;
    }
    public Double getTotal(){
        return total;
    }
    public void setTotal(Double total){
        this.total=total;
    }
    public FormaPago getFormaPago(){
        return formaPago;
    }
    public void setFormaPago(){
        this.formaPago=formaPago;
    }
}