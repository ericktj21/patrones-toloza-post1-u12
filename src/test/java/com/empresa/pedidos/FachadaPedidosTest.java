package com.empresa.pedidos;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.empresa.pedidos.adaptadores.facade.FachadaPedidos;
import com.empresa.pedidos.adaptadores.procesadores.ProcesadorPedidoFactory;
import com.empresa.pedidos.dominio.EstadoPedido;
import com.empresa.pedidos.dominio.Pedido;
import com.empresa.pedidos.dominio.PedidoProcesadoEvent;
import com.empresa.pedidos.dominio.TipoPedido;
import com.empresa.pedidos.dominio.puertos.ProcesadorPedido;
import com.empresa.pedidos.dominio.puertos.RepositorioPedidos;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

@ExtendWith(MockitoExtension.class)
class FachadaPedidosTest {

    @Mock
    private ProcesadorPedidoFactory factory;

    @Mock
    private RepositorioPedidos repositorio;

    @Mock
    private ApplicationEventPublisher publisher;

    @Mock
    private ProcesadorPedido procesador;

    @Test
    void crearPedido_publicaEventoYGuarda() {
        Pedido pedido = new Pedido();
        pedido.setTipo(TipoPedido.ESTANDAR);
        pedido.setSubtotal(50.0);

        when(factory.obtener(TipoPedido.ESTANDAR)).thenReturn(procesador);
        doAnswer(invocation -> {
            Pedido p = invocation.getArgument(0);
            p.setCosto(55.0);
            p.setEstado(EstadoPedido.PROCESADO);
            return null;
        }).when(procesador).procesar(any(Pedido.class));
        when(repositorio.guardar(any(Pedido.class))).thenAnswer(invocation -> invocation.getArgument(0));

        FachadaPedidos fachada = new FachadaPedidos(factory, repositorio, publisher);
        fachada.crearPedido(pedido);

        verify(repositorio).guardar(pedido);
        verify(publisher).publishEvent(any(PedidoProcesadoEvent.class));
    }
}
