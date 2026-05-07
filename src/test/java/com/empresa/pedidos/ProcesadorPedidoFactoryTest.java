package com.empresa.pedidos;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.empresa.pedidos.adaptadores.procesadores.ProcesadorPedidoEstandar;
import com.empresa.pedidos.adaptadores.procesadores.ProcesadorPedidoExpress;
import com.empresa.pedidos.adaptadores.procesadores.ProcesadorPedidoFactory;
import com.empresa.pedidos.adaptadores.procesadores.ProcesadorPedidoInternacional;
import com.empresa.pedidos.dominio.TipoPedido;
import java.util.List;
import org.junit.jupiter.api.Test;

class ProcesadorPedidoFactoryTest {

    @Test
    void obtener_devuelveProcesadorPorTipo() {
        ProcesadorPedidoFactory factory = new ProcesadorPedidoFactory(List.of(
                new ProcesadorPedidoEstandar(),
                new ProcesadorPedidoExpress(),
                new ProcesadorPedidoInternacional()
        ));

        assertTrue(factory.obtener(TipoPedido.ESTANDAR) instanceof ProcesadorPedidoEstandar);
        assertTrue(factory.obtener(TipoPedido.EXPRESS) instanceof ProcesadorPedidoExpress);
        assertTrue(factory.obtener(TipoPedido.INTERNACIONAL) instanceof ProcesadorPedidoInternacional);
    }
}
