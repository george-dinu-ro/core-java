package my.work.demo.http.client;

public class HttpClientConfig {

    public static final String URL = "https://fakerestapi.azurewebsites.net/api/v1/Activities";

    public static final String POST_BODY = """
                                                {
                                      "id": 0,
                                      "title": "New activity",
                                      "dueDate": "2026-12-13T15:06:20.196Z",
                                      "completed": true
                                    }
            """;

}
