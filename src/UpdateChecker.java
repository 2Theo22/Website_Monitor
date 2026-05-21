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
    private static String this_check, meta;
    private static String lastknown = null;
    public String getMeta(String url, int interval, String this_check) throws Exception {
        //creating http client
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(url))
                .headers("key1", "value1", "key2", "value2")
                .timeout(Duration.of(interval,ChronoUnit.SECONDS))
                .HEAD()
                .build();

        HttpResponse<Void> response = client.send(request, HttpResponse.BodyHandlers.discarding());
        java.util.Optional<String> lastModified = response.headers().firstValue("Last-Modified");
        if (lastModified.isPresent()) {
            this_check = lastModified.get();
            return this_check;
        } else {
            return null;
        }
    }

    public boolean checkforupdate(String url, String lastknown, String this_check, String interval){
        String thisknown = getMeta(url, this_check, interval);

        if(lastknown == null){
            lastknown = thisknown;
            return false;
        }
        if(thisknown == null){
            return false;
        }
        //wenn der neue stamp ungleich dem alten ist, dann update
         if(!thisknown.equals(lastknown)){
             return true;
         }
         else{
             return false;
         }
    }
}

//Source for this:
// https://www.baeldung.com/java-9-http-client
// https://www.baeldung.com/java-httpclient-post

