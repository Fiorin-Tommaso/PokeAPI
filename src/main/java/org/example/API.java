package org.example;

import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class API {
    private HttpClient client;
    private final String BASE_URL = "https://pokeapi.co/api/v2/";

    public API() {
        this.client = HttpClient.newHttpClient();
    }

    public Pokemon getPockemonByName(String name) throws URISyntaxException, IOException, InterruptedException {
        HttpRequest request =
                HttpRequest.newBuilder()
                .GET()
                .uri(new URI(BASE_URL + "pokemon/" + name))
                .build();

        HttpResponse<String> httpResponse = client.send(request, HttpResponse.BodyHandlers.ofString());

        if(httpResponse.statusCode() != 200) {
            throw new RuntimeException("Failed : HTTP error code : " + httpResponse.statusCode() + "\n");
        }

        Gson gson = new Gson();

        return gson.fromJson(httpResponse.body(), Pokemon.class);

    }

}
