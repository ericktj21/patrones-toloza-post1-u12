package com.empresa.pedidos;

import static org.mockito.Mockito.any;
import static org.mockito.Mockito.verify;

import com.empresa.pedidos.dominio.Pedido;
import com.empresa.pedidos.dominio.PedidoProcesadoEvent;
import com.empresa.pedidos.infraestructura.notificaciones.NotificacionEmail;
import com.empresa.pedidos.infraestructura.notificaciones.NotificacionLog;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.SpyBean;
import org.springframework.context.ApplicationEventPublisher;

@SpringBootTest
class PedidoEventosIntegrationTest {

    @Autowired
    private ApplicationEventPublisher publisher;

    @SpyBean
    private NotificacionEmail notificacionEmail;

    @SpyBean
    private NotificacionLog notificacionLog;

    @Test
    void publicarEvento_disparaListeners() {
        Pedido pedido = new Pedido();
        pedido.setId(99L);

        publisher.publishEvent(new PedidoProcesadoEvent(pedido));

        verify(notificacionEmail).notificar(any(PedidoProcesadoEvent.class));
        verify(notificacionLog).notificar(any(PedidoProcesadoEvent.class));
    }
}
