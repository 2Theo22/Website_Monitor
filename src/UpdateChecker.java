//this class takes the website url and checks if the stored etag of that website equals the new etag

import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.temporal.ChronoUnit;

public class UpdateChecker {
    static String url = "https://www.google.com/";
    static int interval = 50;

    public String getMeta(String url, int interval) throws Exception {
        //creating http client
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(url))
                .headers("key1", "value1", "key2", "value2")
                .timeout(Duration.of(interval,ChronoUnit.SECONDS))
                .HEAD()
                .build();

        HttpResponse<void> response = client.send(request, HttpResponse.BodyHandlers.discarding());
        java.util.Optional<String> lastModified = response.headers().firstValue("Last-Modified");
        if (lastModified.isPresent()) {
            return lastModified.get();
        } else {
            return null;
        }

    }
}

//Source for this:
// https://www.baeldung.com/java-9-http-client
// https://www.baeldung.com/java-httpclient-post
