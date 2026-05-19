//this class takes the website url and checks if the stored etag of that website equals the new etag

import java.net.URI;
import java.net.URL;
import java.net.http.HttpRequest;
import java.time.Duration;
import java.time.temporal.ChronoUnit;

public class UpdateChecker {
    static String url = "https://www.google.com/";
    static int interval = 50;

    public String getMeta(String url, int interval){
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(url))
                .headers("key1", "value1", "key2", "value2")
                .timeout(Duration.of(interval,ChronoUnit.SECONDS))
                .HEAD()
                .build();
    }
}

//Source for this: https://www.baeldung.com/java-9-http-client
