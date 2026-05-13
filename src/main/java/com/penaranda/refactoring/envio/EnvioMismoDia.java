package com.penaranda.refactoring.envio;

import com.penaranda.refactoring.model.Pedido;
import org.springframework.stereotype.Component;

/**
 * Estrategia de envio mismo dia.
 * Tarifa fija de $24.99 para entregas el mismo dia.
 */
@Component("mismoDia")
public class EnvioMismoDia implements EstrategiaEnvio {

    @Override
    public double calcularCosto(Pedido pedido) {
        return 24.99;
    }
}
