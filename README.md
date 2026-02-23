[Tennis_README.md](https://github.com/user-attachments/files/25497220/Tennis_README.md)
# Sistema de Puntuacion de Tenis (TDD)

## Objetivo
Implementar la puntuacion de un juego de tenis siguiendo TDD y con alta cobertura de tests.

## Reglas basicas
- Puntuacion por punto: 0, 15, 30, 40 (Love, Fifteen, Thirty, Forty).
- Deuce: 40-40.
- Ventaja: un jugador anota despues de deuce.
- Gana: al menos 4 puntos y 2 de ventaja.

## Estructura del codigo
- `TennisGame`: orquesta el juego.
- `IScorer`: interfaz para calcular la puntuacion.
- `RegularScorer`, `DeuceScorer`, `AdvantageScorer`, `WinnerScorer`: logica por estado.

## Tests
- Unitarios por scorer.
- Integracion con `TennisGameTest`.

## Ejecutar tests
```bash
mvn test
```

## Cobertura
```bash
mvn test jacoco:report
```
Reporte en `target/site/jacoco/index.html`.
