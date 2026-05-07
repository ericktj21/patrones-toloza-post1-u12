# U12 Post 1 - Integracion de Patrones

## Arquitectura
- Paquetes feature-first con capas dominio, aplicacion, infraestructura y adaptadores.

## Patrones integrados
- Strategy: ProcesadorPedido + implementaciones.
- Factory: ProcesadorPedidoFactory selecciona la estrategia.
- Observer: PedidoProcesadoEvent + listeners de notificacion.
- Facade: FachadaPedidos expone operaciones al controlador.

## Metricas (SonarQube)
| Metrica | Antes | Despues |
|--------|-------|---------|
| Cyclomatic Complexity | X | X |
| Cognitive Complexity | X | X |
| Cobertura | X% | X% |

## Capturas
![Dashboard](img/sonar-dashboard.png)
![Quality Gate](img/sonar-quality-gate.png)
![Cobertura](img/sonar-cobertura.png)

## Pruebas
- 4 pruebas unitarias (una por patron).
- 1 prueba de integracion con @SpringBootTest.

## Notas
- Las capturas se guardan en la carpeta img/.
