# U12 Post 1 - Integracion de Patrones

## Arquitectura
Estructura feature-first con capas: dominio, aplicacion, infraestructura y
adaptadores (facade, rest, procesadores).

## Patrones integrados (y por que)
- Strategy: `ProcesadorPedido` encapsula el algoritmo de calculo por tipo.
- Factory: `ProcesadorPedidoFactory` selecciona la estrategia en tiempo de ejecucion.
- Observer: `PedidoProcesadoEvent` desacopla notificaciones por canal.
- Facade: `FachadaPedidos` simplifica el acceso desde el controlador REST.

## Metricas (SonarQube)
| Metrica | Antes | Despues |
|--------|-------|---------|
| Bugs (Reliability) | 2 | 0 |
| Code Smells (Maintainability) | 4 | 1 |
| Cobertura | 0.0% | 0.0% |
| Cyclomatic Complexity (servicio principal) | 4 | 1 |
| Cognitive Complexity (servicio principal) | 6 | 0 |

## Capturas
![Dashboard inicial](img/dashboardInicial.png)
![Dashboard final](img/dashboarFinal.png)
![Prueba ArchUnit](img/test.png)

## Pruebas
- Unitarias: `ProcesadorPedidoEstandarTest`, `ProcesadorPedidoFactoryTest`,
  `NotificacionLogTest`, `FachadaPedidosTest`.
- Integracion: `PedidoEventosIntegrationTest` con `@SpringBootTest`.
- Arquitectura: `ArquitecturaTest` (ArchUnit).

## Ejecucion
1. Ejecutar pruebas: `mvn test`.
2. Ejecutar ArchUnit: `mvn test -Dtest=ArquitecturaTest`.
3. Levantar app: `mvn spring-boot:run`.
