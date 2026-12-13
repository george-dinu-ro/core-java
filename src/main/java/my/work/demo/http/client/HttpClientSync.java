package my.work.demo.http.client;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpClientSync {

    static void main() {
        HttpClientSync.getMethod();
        HttpClientSync.postMethod();
    }

    private static void getMethod() {
        System.out.println("\ngetMethod");
        HttpClient client = HttpClient.newHttpClient();

        try (client) {
            HttpRequest request = HttpRequest
                    .newBuilder(new URI(HttpClientConfig.URL))
                    .GET()
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("Status: " + response.statusCode());
            System.out.println("Headers: " + response.headers().map());
            System.out.println("Body: " + response.body());

        } catch (URISyntaxException | IOException | InterruptedException e) {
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
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("Status: " + response.statusCode());
            System.out.println("Headers: " + response.headers().map());
            System.out.println("Body: " + response.body());

        } catch (URISyntaxException | IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
