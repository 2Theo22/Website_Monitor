//Von: Theodor Adam
//SWE-D SS2026 Sheet 4 & 5


package com.uas.project.notification;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Base64;

public class PhoneNotificator {
    private static final HttpClient CLIENT = HttpClient.newHttpClient();

    static void sendNotification(String to, String notification){
        String sid = System.getenv("TWILIO_SID");
        String token = System.getenv("TWILIO_TOKEN");
        String from = System.getenv("TWILIO_FROM");
        if(sid == null || token == null || from == null){
            System.out.println("[Phone simulated - TWILIO_* not set] to " + to + ": " + notification);
            return;
        }
        try {
            String form = "To=" + enc(to) + "&From=" + enc(from) + "&Body=" + enc(notification);
            String auth = Base64.getEncoder().encodeToString((sid + ":" + token).getBytes(StandardCharsets.UTF_8));
            HttpRequest request = HttpRequest.newBuilder(
                            URI.create("https://api.twilio.com/2010-04-01/Accounts/" + sid + "/Messages.json"))
                    .timeout(Duration.ofSeconds(15))
                    .header("Authorization", "Basic " + auth)
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .POST(HttpRequest.BodyPublishers.ofString(form))
                    .build();
            HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
            if(response.statusCode() >= 200 && response.statusCode() < 300){
                System.out.println("[Phone] SMS sent to " + to);
            } else {
                System.out.println("[Phone] SMS to " + to + " failed: HTTP " + response.statusCode() + " " + response.body());
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            System.out.println("[Phone] SMS to " + to + " failed: " + e.getMessage());
        }
    }

    private static String enc(String s){
        return URLEncoder.encode(s, StandardCharsets.UTF_8);
    }
}
