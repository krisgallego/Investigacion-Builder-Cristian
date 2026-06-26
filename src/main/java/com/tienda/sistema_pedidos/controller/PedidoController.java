package com.tienda.sistema_pedidos.controller;

import com.tienda.sistema_pedidos.model.Pedido;
import com.tienda.sistema_pedidos.model.Producto;
import com.tienda.sistema_pedidos.service.PedidoService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @GetMapping("/ejemplo1")
    public String crearPedidoEjemplo1() {
        Pedido pedido = pedidoService.crearPedidoEjemplo1();
        return pedido.toString();
    }

    @GetMapping("/ejemplo2")
    public String crearPedidoEjemplo2() {
        Pedido pedido = pedidoService.crearPedidoEjemplo2();
        return pedido.toString();
    }

    @PostMapping("/crear")
    public String crearPedidoPersonalizado() {
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto("Smartphone Samsung", 2500000, 1));
        productos.add(new Producto("Funda protectora", 25000, 2));

        Pedido pedido = new Pedido.Builder()
                .conProductos(productos)
                .conDireccionEnvio("Avenida Principal #78-90, Cali")
                .conMetodoPago("PSE")
                .conNotaEspecial("Llamar antes de entregar")
                .conTipoEnvio("Standard")
                .build();

        return pedido.toString();
    }
}