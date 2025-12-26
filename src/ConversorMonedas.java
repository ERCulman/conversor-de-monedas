import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConversorMonedas{

    //Creamos la constante para la URL base de la API
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";

    //Inyectamos dependencias
    private final HttpClient client;
    private final Gson gson;

    //Constructor
    public ConversorMonedas(){
        this.client = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    //
    public MonedaResponse consultarMoneda(String monedaBase){

        //Construímos la URL para consultar la moneda base
        String url = BASE_URL + ApiConfig.getApiKey() + "/latest/" + monedaBase;

        //Creamos la solicitud - Request
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        try{
            //Enviar solicitud (Request) y esperar la respuesta (Response)
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            //Parsear (Convertir la respuesta en formato a JSON a Objeto Java)
            return gson.fromJson(response.body(), MonedaResponse.class);
        }catch (Exception e){
            throw new RuntimeException("Error al conectar con la API: " + e.getMessage());
        }
    }
}