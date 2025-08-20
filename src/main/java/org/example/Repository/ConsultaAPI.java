package org.example.Repository;

import com.google.gson.Gson;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaAPI {

    // ¡IMPORTANTE! Reemplaza esta cadena con tu clave de API personal.
    private static final String API_KEY = "a42ceebc3373dcfa832ca757";

    /**
     * Realiza una solicitud a la API de ExchangeRate para convertir una cantidad de una moneda a otra.
     *
     * @param monedaOrigen El código de la moneda de origen (ej. "USD").
     * @param monedaDestino El código de la moneda de destino (ej. "BRL").
     * @param cantidad La cantidad de la moneda de origen a convertir.
     * @return Un objeto Moneda que contiene los detalles de la conversión.
     * @throws RuntimeException si ocurre un error durante la solicitud HTTP o el procesamiento de la respuesta.
     */
    public Moneda realizarConversion(String monedaOrigen, String monedaDestino, double cantidad) {
        // Construye la URL para la solicitud a la API.
        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/" + API_KEY + "/pair/" +
                monedaOrigen + "/" + monedaDestino + "/" + cantidad);

        // Crea un cliente HTTP.
        HttpClient client = HttpClient.newHttpClient();

        // Crea la solicitud HTTP GET.
        HttpRequest request = HttpRequest.newBuilder()
                .uri(direccion)
                .build();

        try {
            // Envía la solicitud y obtiene la respuesta.
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            // Verifica si la solicitud fue exitosa (código 200).
            if (response.statusCode() != 200) {
                throw new RuntimeException("Error en la respuesta de la API. Código: " + response.statusCode());
            }

            // Utiliza Gson para convertir el cuerpo de la respuesta (JSON) a un objeto Moneda.
            return new Gson().fromJson(response.body(), Moneda.class);

        } catch (IOException | InterruptedException e) {
            // Captura y relanza excepciones de red o de interrupción como una RuntimeException.
            throw new RuntimeException("No se pudo realizar la conversión: " + e.getMessage());
        }
    }
}
