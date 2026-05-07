package com.empresa.pedidos;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import com.empresa.pedidos.dominio.Pedido;
import com.empresa.pedidos.dominio.PedidoProcesadoEvent;
import com.empresa.pedidos.infraestructura.notificaciones.NotificacionLog;
import org.junit.jupiter.api.Test;

class NotificacionLogTest {

    @Test
    void notificar_noFalla() {
        NotificacionLog log = new NotificacionLog();
        Pedido pedido = new Pedido();
        pedido.setId(1L);
        pedido.setCosto(10.0);

        assertDoesNotThrow(() -> log.notificar(new PedidoProcesadoEvent(pedido)));
    }
}
