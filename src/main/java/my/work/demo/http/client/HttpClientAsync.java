package my.work.demo.http.client;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public class HttpClientAsync {

    static void main() {
        HttpClientAsync.getMethod();
        HttpClientAsync.postMethod();
    }

    private static void getMethod() {
        System.out.println("\ngetMethod");
        HttpClient client = HttpClient.newHttpClient();

        try (client) {
            HttpRequest request = HttpRequest
                    .newBuilder(new URI(HttpClientConfig.URL))
                    .GET()
                    .build();
            CompletableFuture<HttpResponse<String>> response = client.sendAsync(request, HttpResponse.BodyHandlers.ofString());

            response.thenAccept(r -> {
                System.out.println("Status: " + r.statusCode());
                System.out.println("Headers: " + r.headers().map());
                System.out.println("Body: " + r.body());
            });

        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    private static void postMethod() {
        System.out.println("\npostMethod");
        HttpClient client = HttpClient.newHttpClient();

        try (client) {
            HttpRequest request = HttpRequest
                    .newBuilder(new URI(HttpClientConfig.URL))
                    .POST(HttpRequest.BodyPublishers.ofString(HttpClientConfig.POST_BODY))
                    .header("Content-Type", "application/json")
                    .build();

            CompletableFuture<HttpResponse<String>> response = client.sendAsync(request, HttpResponse.BodyHandlers.ofString());

            response.thenAccept(r -> {
                System.out.println("Status: " + r.statusCode());
                System.out.println("Headers: " + r.headers().map());
                System.out.println("Body: " + r.body());
            });

        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

}
