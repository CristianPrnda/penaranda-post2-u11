package com.penaranda.refactoring.service;

import com.penaranda.refactoring.envio.EstrategiaEnvio;
import com.penaranda.refactoring.model.Cliente;
import com.penaranda.refactoring.model.Pedido;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

/**
 * Servicio de gestion de envios y credito.
 *
 * <p>Refactorizacion aplicada:
 * <ul>
 *   <li>calcularEnvio: Switch Statement smell (CC=5) reemplazado con
 *       Replace Conditional with Polymorphism via patron Strategy (CC=1).</li>
 *   <li>aprobarCredito: Arrow Code (CC=6) reemplazado con Guard Clauses (CC=2).</li>
 * </ul>
 */
@Service
public class EnvioService {

    private final Map<String, EstrategiaEnvio> estrategias;

    /**
     * Inyeccion por constructor de todas las implementaciones de EstrategiaEnvio.
     * Spring resuelve el Map<String, EstrategiaEnvio> automaticamente usando
     * el nombre del bean (@Component("ESTANDAR"), etc.) como clave.
     */
    public EnvioService(Map<String, EstrategiaEnvio> estrategias) {
        this.estrategias = estrategias;
    }

    /**
     * Calcula el costo de envio delegando a la estrategia correspondiente.
     * CC = 1 (sin ramas condicionales en este metodo).
     *
     * @param pedido   pedido con el total de la compra
     * @param tipoEnvio clave del tipo de envio (ESTANDAR, EXPRESS, MISMO_DIA, GRATIS)
     * @return costo calculado segun la estrategia
     * @throws IllegalArgumentException si el tipo de envio no existe
     */
    public double calcularEnvio(Pedido pedido, String tipoEnvio) {
        return Optional.ofNullable(estrategias.get(tipoEnvio))
                .orElseThrow(() -> new IllegalArgumentException(
                        "Tipo de envio desconocido: " + tipoEnvio))
                .calcularCosto(pedido);
    }

    /**
     * Evalua si se aprueba un credito para un cliente dado un monto solicitado.
     * Guard Clauses reemplazan el arrow code original.
     * CC = 2 (una sola ruta feliz, cinco retornos anticipados).
     *
     * @param c     cliente solicitante
     * @param monto monto de credito solicitado
     * @return "APROBADO" si cumple todos los criterios, "RECHAZADO" en caso contrario
     */
    private static final String RECHAZADO = "RECHAZADO";

public String aprobarCredito(Cliente c, double monto) {
    if (c == null)                          return RECHAZADO;
    if (!c.isActivo())                      return RECHAZADO;
    if (c.getScore() < 600)                 return RECHAZADO;
    if (monto <= 0)                         return RECHAZADO;
    if (monto > c.getLimiteCredito())       return RECHAZADO;
    return "APROBADO";
}
}
