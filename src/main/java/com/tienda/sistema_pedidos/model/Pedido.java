package com.tienda.sistema_pedidos.model;

import java.util.List;

public class Pedido {

    private List<Producto> productos;
    private String direccionEnvio;
    private String metodoPago;
    private String notaEspecial;
    private String fechaEntrega;
    private String tipoEnvio;

    private Pedido() {
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public String getDireccionEnvio() {
        return direccionEnvio;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public String getNotaEspecial() {
        return notaEspecial;
    }

    public String getFechaEntrega() {
        return fechaEntrega;
    }

    public String getTipoEnvio() {
        return tipoEnvio;
    }

    public static class Builder {
        private Pedido pedido;

        public Builder() {
            pedido = new Pedido();
        }

        public Builder conProductos(List<Producto> productos) {
            pedido.productos = productos;
            return this;
        }

        public Builder conDireccionEnvio(String direccion) {
            pedido.direccionEnvio = direccion;
            return this;
        }

        public Builder conMetodoPago(String metodo) {
            pedido.metodoPago = metodo;
            return this;
        }

        public Builder conNotaEspecial(String nota) {
            pedido.notaEspecial = nota;
            return this;
        }

        public Builder conFechaEntrega(String fecha) {
            pedido.fechaEntrega = fecha;
            return this;
        }

        public Builder conTipoEnvio(String tipo) {
            pedido.tipoEnvio = tipo;
            return this;
        }

        public Pedido build() {
            if (pedido.productos == null || pedido.productos.isEmpty()) {
                throw new IllegalStateException("El pedido debe tener al menos un producto");
            }
            if (pedido.direccionEnvio == null || pedido.direccionEnvio.isEmpty()) {
                throw new IllegalStateException("La dirección de envío es obligatoria");
            }
            if (pedido.metodoPago == null || pedido.metodoPago.isEmpty()) {
                throw new IllegalStateException("El método de pago es obligatorio");
            }
            return pedido;
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("PEDIDO\n");
        sb.append("Productos:\n");
        for (Producto p : productos) {
            sb.append("  - ").append(p).append("\n");
        }
        sb.append("Dirección de envío: ").append(direccionEnvio).append("\n");
        sb.append("Método de pago: ").append(metodoPago).append("\n");
        if (notaEspecial != null) {
            sb.append("Nota especial: ").append(notaEspecial).append("\n");
        }
        if (fechaEntrega != null) {
            sb.append("Fecha de entrega: ").append(fechaEntrega).append("\n");
        }
        if (tipoEnvio != null) {
            sb.append("Tipo de envío: ").append(tipoEnvio).append("\n");
        }
        return sb.toString();
    }
}
