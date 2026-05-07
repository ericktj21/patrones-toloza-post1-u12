package com.empresa.pedidos;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.empresa.pedidos.adaptadores.procesadores.ProcesadorPedidoEstandar;
import com.empresa.pedidos.dominio.EstadoPedido;
import com.empresa.pedidos.dominio.Pedido;
import com.empresa.pedidos.dominio.TipoPedido;
import org.junit.jupiter.api.Test;

class ProcesadorPedidoEstandarTest {

    @Test
    void procesarPedido_estandar_calculaCosto() {
        Pedido pedido = new Pedido();
        pedido.setTipo(TipoPedido.ESTANDAR);
        pedido.setSubtotal(100.0);

        new ProcesadorPedidoEstandar().procesar(pedido);

        assertEquals(110.0, pedido.getCosto(), 0.001);
        assertEquals(EstadoPedido.PROCESADO, pedido.getEstado());
    }
}
