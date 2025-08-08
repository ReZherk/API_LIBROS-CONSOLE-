package com.rezherk.libreria.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsumoAPI {

    public String obtenerDatos(String url) {
        HttpClient client = HttpClient.newBuilder()//HttpClient.newBuilder() → Crea un cliente configurable
                .followRedirects(HttpClient.Redirect.NORMAL)//followRedirects(...) → Le dice al cliente cómo manejar redirecciones.
                .build();//build() → Construye el cliente con esa configuración

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = null;

        try {
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println(" Código HTTP: " + response.statusCode());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Error al consumir la API  " + e);
        }

        String json = response.body();
        return json;
    }
}
