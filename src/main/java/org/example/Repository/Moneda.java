package org.example.Repository;

/**
 * Representa la estructura de la respuesta JSON de la API de ExchangeRate-API.
 * Se utiliza un 'record' para crear una clase de datos inmutable de forma concisa.
 *
 * @param base_code Código de la moneda de origen (ej. "USD").
 * @param target_code Código de la moneda de destino (ej. "ARS").
 * @param conversion_rate Tasa de conversión entre las dos monedas.
 * @param conversion_result El resultado final de la conversión del monto especificado.
 */
public record Moneda(String base_code,
                     String target_code,
                     double conversion_rate,
                     double conversion_result) {
}
