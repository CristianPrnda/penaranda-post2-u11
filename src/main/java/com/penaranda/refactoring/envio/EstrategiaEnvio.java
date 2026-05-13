package com.penaranda.refactoring.envio;

import com.penaranda.refactoring.model.Pedido;

/**
 * Interfaz que define el contrato para las estrategias de calculo de envio.
 * Aplica el patron Strategy combinado con Replace Conditional with Polymorphism.
 * Cada implementacion encapsula la logica de un tipo de envio especifico,
 * permitiendo agregar nuevos tipos sin modificar EnvioService (Open/Closed Principle).
 */
public interface EstrategiaEnvio {
    double calcularCosto(Pedido pedido);
}
