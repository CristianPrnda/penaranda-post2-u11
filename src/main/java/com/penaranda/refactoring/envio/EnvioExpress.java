package com.penaranda.refactoring.envio;

import com.penaranda.refactoring.model.Pedido;
import org.springframework.stereotype.Component;

/**
 * Estrategia de envio express.
 * Tarifa fija de $12.99 independientemente del total del pedido.
 */
@Component("express")
public class EnvioExpress implements EstrategiaEnvio {

    @Override
    public double calcularCosto(Pedido pedido) {
        return 12.99;
    }
}
