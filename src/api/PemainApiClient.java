package api;

import java.net.URI;
import java.net.http.*;
import java.util.HashMap;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import model.Pemain;

public class PemainApiClient {

    private static final String BASE_URL =
        "http://localhost/application-tier-php/public/pemain";

    private final HttpClient client = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public List<Pemain> findAll() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        ApiResponse<List<Pemain>> apiResp = gson.fromJson(
                response.body(),
                new TypeToken<ApiResponse<List<Pemain>>>(){}.getType()
        );

        if (!apiResp.success)
            throw new Exception(apiResp.message);

        return apiResp.data;
    }

    public void create(Pemain p) throws Exception {
    HashMap<String, Object> body = new HashMap<>();
    body.put("nama_pemain", p.getNamaPemain());
    body.put("posisi", p.getPosisi());
    body.put("nomor_punggung", p.getNomorPunggung());
    body.put("usia", p.getUsia());
    body.put("status", p.getStatus());

    String json = gson.toJson(body);

    HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();

    handleResponse(client.send(request, HttpResponse.BodyHandlers.ofString()));
}


   public void update(Pemain p) throws Exception {
    HashMap<String, Object> body = new HashMap<>();
    body.put("nama_pemain", p.getNamaPemain());
    body.put("posisi", p.getPosisi());
    body.put("nomor_punggung", p.getNomorPunggung());
    body.put("usia", p.getUsia());
    body.put("status", p.getStatus());

    String json = gson.toJson(body);

    HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(BASE_URL + "/" + p.getIdPemain()))
            .header("Content-Type", "application/json")
            .PUT(HttpRequest.BodyPublishers.ofString(json))
            .build();

    handleResponse(client.send(request, HttpResponse.BodyHandlers.ofString()));
}


    public void delete(int id) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + id))
                .DELETE()
                .build();

        handleResponse(client.send(request, HttpResponse.BodyHandlers.ofString()));
    }

    private void handleResponse(HttpResponse<String> response) throws Exception {
        ApiResponse<?> apiResp =
                gson.fromJson(response.body(), ApiResponse.class);

        if (!apiResp.success)
            throw new Exception(apiResp.message);
    }

    private static class ApiResponse<T> {
        boolean success;
        T data;
        String message;
    }
}
