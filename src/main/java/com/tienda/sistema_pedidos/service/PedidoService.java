package com.tienda.sistema_pedidos.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.tienda.sistema_pedidos.model.Pedido;
import com.tienda.sistema_pedidos.model.Producto;

@Service
public class PedidoService {

    public Pedido crearPedidoEjemplo1() {
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto("Laptop Dell", 1200000, 1));
        productos.add(new Producto("Mouse inalámbrico", 45000, 2));
        productos.add(new Producto("Teclado mecánico", 180000, 1));

        return new Pedido.Builder()
                .conProductos(productos)
                .conDireccionEnvio("Calle 123 #45-67, Bogotá")
                .conMetodoPago("Tarjeta de crédito")
                .conNotaEspecial("Entregar en la puerta principal")
                .conFechaEntrega("2026-07-01")
                .conTipoEnvio("Express")
                .build();
    }

    public Pedido crearPedidoEjemplo2() {
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto("Camisa deportiva", 85000, 3));

        return new Pedido.Builder()
                .conProductos(productos)
                .conDireccionEnvio("Carrera 7 #15-20, Medellín")
                .conMetodoPago("Efectivo contra entrega")
                .build();
    }
}
