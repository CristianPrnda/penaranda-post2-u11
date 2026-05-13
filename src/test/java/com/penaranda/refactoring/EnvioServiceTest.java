package com.penaranda.refactoring;

import com.penaranda.refactoring.envio.*;
import com.penaranda.refactoring.model.Cliente;
import com.penaranda.refactoring.model.Pedido;
import com.penaranda.refactoring.service.EnvioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas de regresion para EnvioService.
 * Escritas ANTES de refactorizar (Paso 2) y reutilizadas para verificar
 * que la refactorizacion no introdujo regresiones (Paso 4 y 5).
 */
class EnvioServiceTest {

    private EnvioService service;

    @BeforeEach
    void setUp() {
        Map<String, EstrategiaEnvio> estrategias = Map.of(
    "estandar",  new EnvioEstandar(),
    "express",   new EnvioExpress(),
    "mismoDia",  new EnvioMismoDia(),
    "gratis",    new EnvioGratis()
);
        service = new EnvioService(estrategias);
    }

    // -----------------------------------------------------------------------
    // calcularEnvio — pruebas base (Paso 2)
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("Envio ESTANDAR con total alto debe ser gratis")
    void calcularEnvio_estandar_conTotalAlto_debeSerGratis() {
        Pedido p = new Pedido();
        p.setTotal(60.0);
        assertEquals(0.0, service.calcularEnvio(p, "estandar"), 0.001);
    }

    @Test
    @DisplayName("Envio ESTANDAR con total bajo debe costar 5.99")
    void calcularEnvio_estandar_conTotalBajo_debeCobrar() {
        Pedido p = new Pedido();
        p.setTotal(30.0);
        assertEquals(5.99, service.calcularEnvio(p, "estandar"), 0.001);
    }

    @Test
    @DisplayName("Envio EXPRESS debe costar 12.99")
    void calcularEnvio_express_debeCobrarTarifaFija() {
        Pedido p = new Pedido();
        p.setTotal(20.0);
        assertEquals(12.99, service.calcularEnvio(p, "express"), 0.001);
    }

    @Test
    @DisplayName("Envio MISMO_DIA debe costar 24.99")
    void calcularEnvio_mismoDia_debeCobrarTarifaFija() {
        Pedido p = new Pedido();
        p.setTotal(10.0);
        assertEquals(24.99, service.calcularEnvio(p, "mismoDia"), 0.001);
    }

    @Test
    @DisplayName("Envio GRATIS debe costar 0")
    void calcularEnvio_gratis_debeSer0() {
        Pedido p = new Pedido();
        p.setTotal(100.0);
        assertEquals(0.0, service.calcularEnvio(p, "gratis"), 0.001);
    }

    @Test
    @DisplayName("Tipo de envio desconocido debe lanzar excepcion")
    void calcularEnvio_tipoDesconocido_debeLanzarExcepcion() {
        Pedido p = new Pedido();
        p.setTotal(10.0);
        assertThrows(IllegalArgumentException.class,
                () -> service.calcularEnvio(p, "HELICOPTERO"));
    }

    // -----------------------------------------------------------------------
    // aprobarCredito — pruebas base (Paso 2)
    // -----------------------------------------------------------------------

    @Test
    @DisplayName("Cliente nulo debe rechazarse")
    void aprobarCredito_clienteNulo_debeRechazar() {
        assertEquals("RECHAZADO", service.aprobarCredito(null, 1000));
    }

    @Test
    @DisplayName("Cliente inactivo debe rechazarse")
    void aprobarCredito_clienteInactivo_debeRechazar() {
        Cliente c = new Cliente("Juan", false, 700, 5000);
        assertEquals("RECHAZADO", service.aprobarCredito(c, 1000));
    }

    @Test
    @DisplayName("Cliente con score bajo debe rechazarse")
    void aprobarCredito_scoreBajo_debeRechazar() {
        Cliente c = new Cliente("Ana", true, 550, 5000);
        assertEquals("RECHAZADO", service.aprobarCredito(c, 1000));
    }

    @Test
    @DisplayName("Monto cero debe rechazarse")
    void aprobarCredito_montoCero_debeRechazar() {
        Cliente c = new Cliente("Pedro", true, 700, 5000);
        assertEquals("RECHAZADO", service.aprobarCredito(c, 0));
    }

    @Test
    @DisplayName("Monto que supera el limite debe rechazarse")
    void aprobarCredito_montoSuperaLimite_debeRechazar() {
        Cliente c = new Cliente("Maria", true, 700, 1000);
        assertEquals("RECHAZADO", service.aprobarCredito(c, 2000));
    }

    @Test
    @DisplayName("Cliente valido con monto dentro del limite debe aprobarse")
    void aprobarCredito_clienteValido_debeAprobar() {
        Cliente c = new Cliente("Carlos", true, 750, 5000);
        assertEquals("APROBADO", service.aprobarCredito(c, 3000));
    }

    @Test
@DisplayName("Envio ESTANDAR con total exactamente 50 debe cobrar")
void calcularEnvio_estandar_conTotalExacto50_debeCobrar() {
    Pedido p = new Pedido();
    p.setTotal(50.0);
    assertEquals(5.99, service.calcularEnvio(p, "estandar"), 0.001);
}

@Test
@DisplayName("Cliente con score exactamente 600 debe aprobarse")
void aprobarCredito_scoreExacto600_debeAprobar() {
    Cliente c = new Cliente("Luis", true, 600, 5000);
    assertEquals("APROBADO", service.aprobarCredito(c, 1000));
}

@Test
@DisplayName("Monto negativo debe rechazarse")
void aprobarCredito_montoNegativo_debeRechazar() {
    Cliente c = new Cliente("Sofia", true, 700, 5000);
    assertEquals("RECHAZADO", service.aprobarCredito(c, -100));
}

@Test
@DisplayName("Monto exactamente igual al limite debe aprobarse")
void aprobarCredito_montoIgualAlLimite_debeAprobar() {
    Cliente c = new Cliente("Rosa", true, 700, 3000);
    assertEquals("APROBADO", service.aprobarCredito(c, 3000));
}

@Test
@DisplayName("Pedido con total cero en ESTANDAR debe cobrar")
void calcularEnvio_estandar_conTotalCero_debeCobrar() {
    Pedido p = new Pedido();
    p.setTotal(0.0);
    assertEquals(5.99, service.calcularEnvio(p, "estandar"), 0.001);
}

@Test
@DisplayName("Envio GRATIS con cualquier total debe ser cero")
void calcularEnvio_gratis_conTotalAlto_debeSer0() {
    Pedido p = new Pedido();
    p.setTotal(200.0);
    assertEquals(0.0, service.calcularEnvio(p, "gratis"), 0.001);
}

@Test
@DisplayName("Pedido con descripcion no afecta calculo de envio")
void calcularEnvio_express_conDescripcion_debeCobrarTarifaFija() {
    Pedido p = new Pedido(15.0, "Pedido de prueba");
    assertEquals(12.99, service.calcularEnvio(p, "express"), 0.001);
}

@Test
@DisplayName("Cliente con limite exacto de credito y monto igual debe aprobarse")
void aprobarCredito_montoExactoAlLimite_debeAprobar() {
    Cliente c = new Cliente("Laura", true, 650, 2000);
    assertEquals("APROBADO", service.aprobarCredito(c, 2000));
}

@Test
@DisplayName("Cliente activo con score 599 debe rechazarse")
void aprobarCredito_score599_debeRechazar() {
    Cliente c = new Cliente("Mario", true, 599, 5000);
    assertEquals("RECHAZADO", service.aprobarCredito(c, 500));
}

@Test
@DisplayName("Envio mismoDia con pedido de alto valor debe costar 24.99")
void calcularEnvio_mismoDia_conPedidoAltoValor_debeCobrarTarifaFija() {
    Pedido p = new Pedido(500.0, "Pedido urgente");
    assertEquals(24.99, service.calcularEnvio(p, "mismoDia"), 0.001);
}

@Test
@DisplayName("Pedido constructor con argumentos debe asignar valores")
void pedido_constructorConArgumentos_debeAsignarValores() {
    Pedido p = new Pedido(100.0, "Prueba");
    assertEquals(100.0, p.getTotal(), 0.001);
    assertEquals("Prueba", p.getDescripcion());
}

@Test
@DisplayName("Cliente constructor con argumentos debe asignar valores")
void cliente_constructorConArgumentos_debeAsignarValores() {
    Cliente c = new Cliente("Ana", true, 700, 3000);
    assertEquals("Ana", c.getNombre());
    assertTrue(c.isActivo());
    assertEquals(700, c.getScore());
    assertEquals(3000.0, c.getLimiteCredito(), 0.001);
}

@Test
@DisplayName("Pedido setters deben actualizar valores")
void pedido_setters_debenActualizarValores() {
    Pedido p = new Pedido();
    p.setTotal(55.0);
    p.setDescripcion("Test");
    assertEquals(55.0, p.getTotal(), 0.001);
    assertEquals("Test", p.getDescripcion());
}

@Test
@DisplayName("Cliente setters deben actualizar valores")
void cliente_setters_debenActualizarValores() {
    Cliente c = new Cliente();
    c.setNombre("Luis");
    c.setActivo(false);
    c.setScore(620);
    c.setLimiteCredito(1500);
    assertEquals("Luis", c.getNombre());
    assertFalse(c.isActivo());
    assertEquals(620, c.getScore());
    assertEquals(1500.0, c.getLimiteCredito(), 0.001);
}
}
