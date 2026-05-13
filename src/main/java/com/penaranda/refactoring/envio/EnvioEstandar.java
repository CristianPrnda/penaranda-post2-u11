package com.penaranda.refactoring.envio;

import com.penaranda.refactoring.model.Pedido;
import org.springframework.stereotype.Component;

/**
 * Estrategia de envio estandar.
 * Si el total del pedido supera $50, el envio es gratuito; de lo contrario cuesta $5.99.
 */
@Component("estandar")
public class EnvioEstandar implements EstrategiaEnvio {

    @Override
    public double calcularCosto(Pedido pedido) {
        return pedido.getTotal() > 50 ? 0.0 : 5.99;
    }
}
