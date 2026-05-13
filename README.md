# penaranda-post2-u11

**Unidad 11 — Refactorizacion Avanzada y Clean Code Profundo**  
Post-Contenido 2 · Patrones de Diseño de Software · Ingenieria de Sistemas · UDES 2026

---

## Descripcion

Laboratorio de refactorizacion avanzada que aplica dos tecnicas sobre codigo con alta
Complejidad Ciclomatica (CC):

- **Replace Conditional with Polymorphism** (patron Strategy) en `calcularEnvio`
- **Guard Clauses** en `aprobarCredito`

La cobertura de pruebas se verifica con JaCoCo y la calidad del codigo con SonarQube.

---

## Smells identificados

| Metodo | Smell | CC inicial |
|---|---|---|
| `calcularEnvio` | Switch Statement | 5 |
| `aprobarCredito` | Arrow Code (anidamiento excesivo) | 6 |

---

## Tecnicas de refactorizacion aplicadas

### 1. Replace Conditional with Polymorphism — `calcularEnvio`

El `switch` original con 5 ramas se reemplazo con la interfaz `EstrategiaEnvio` y cuatro
implementaciones (`EnvioEstandar`, `EnvioExpress`, `EnvioMismoDia`, `EnvioGratis`).
Spring inyecta automaticamente un `Map<String, EstrategiaEnvio>` usando el nombre del
bean como clave. `EnvioService.calcularEnvio` delega sin ninguna rama condicional.

### 2. Guard Clauses — `aprobarCredito`

El arrow code con cinco niveles de anidamiento se reemplazo con cinco `return "RECHAZADO"`
anticipados, uno por condicion de rechazo. El metodo quedó con exactamente 6 lineas
(5 guards + 1 return final) y CC = 2.

---

## Tabla comparativa de metricas (SonarQube)

| Metodo | CC antes | CC despues | Reduccion |
|---|---|---|---|
| `calcularEnvio` | 5 | 1 | -80 % |
| `aprobarCredito` | 6 | 2 | -67 % |

> **Nota:** Las capturas del dashboard de SonarQube se encuentran en la carpeta `capturas/`.

---

## Quality Gate

El Quality Gate se mantiene en estado **Passed** con cobertura de pruebas >= 80 %
(verificado con JaCoCo + SonarQube).

📸 Ver captura: `capturas/quality-gate-passed.png`

---

## Reflexion — Open/Closed Principle con el patron Strategy

El patron Strategy aplicado en `EnvioService` respeta el principio Open/Closed (OCP)
porque la clase esta **abierta para extension** (agregar un nuevo tipo de envio como
`EnvioProgramado` solo requiere crear una clase que implemente `EstrategiaEnvio` y
anotarla con `@Component("PROGRAMADO")`) pero **cerrada para modificacion** (no es
necesario tocar `EnvioService` ni su metodo `calcularEnvio`). Spring inyecta
automaticamente la nueva estrategia en el mapa de dependencias. Esto elimina el riesgo
de introducir regresiones en la logica de envios existentes cada vez que se extiende
el sistema con un nuevo tipo.

---

## Estructura del proyecto

```
penaranda-post2-u11/
├── capturas/
│   └── quality-gate-passed.png      ← captura del dashboard SonarQube
├── src/
│   ├── main/java/com/penaranda/refactoring/
│   │   ├── RefactoringApplication.java
│   │   ├── model/
│   │   │   ├── Pedido.java
│   │   │   └── Cliente.java
│   │   ├── envio/
│   │   │   ├── EstrategiaEnvio.java  ← interfaz (Strategy)
│   │   │   ├── EnvioEstandar.java
│   │   │   ├── EnvioExpress.java
│   │   │   ├── EnvioMismoDia.java
│   │   │   └── EnvioGratis.java
│   │   └── service/
│   │       └── EnvioService.java     ← refactorizado
│   └── test/java/com/penaranda/refactoring/
│       └── EnvioServiceTest.java     ← 12 pruebas
├── pom.xml
└── README.md
```

---

## Ejecucion

```bash
# Compilar y ejecutar pruebas
mvn clean test

# Analisis SonarQube (requiere SonarQube corriendo en Docker)
mvn clean verify sonar:sonar -Dsonar.token=TU_TOKEN
```

---

## Commits del repositorio

| # | Mensaje | Contenido |
|---|---|---|
| 1 | `test: pruebas base antes de refactorizar (Paso 2)` | EnvioServiceTest con codigo original |
| 2 | `refactor: Replace Conditional with Polymorphism en calcularEnvio (Paso 3)` | EstrategiaEnvio + 4 implementaciones |
| 3 | `refactor: Guard Clauses en aprobarCredito (Paso 4)` | Metodo refactorizado, CC de 6 a 2 |

---

## Autor

Cristian Peñaranda · Ingenieria de Sistemas · UDES · 2026
