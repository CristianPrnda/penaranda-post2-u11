package com.penaranda.refactoring.envio;

import com.penaranda.refactoring.model.Pedido;
import org.springframework.stereotype.Component;

/**
 * Estrategia de envio gratuito.
 * Sin costo de envio aplicado al pedido.
 */
@Component("gratis")
public class EnvioGratis implements EstrategiaEnvio {

    @Override
    public double calcularCosto(Pedido pedido) {
        return 0.0;
    }
}
