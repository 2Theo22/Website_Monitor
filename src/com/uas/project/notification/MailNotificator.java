package com.uas.project.notification;

import javax.net.ssl.SSLSocketFactory;
import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class MailNotificator {
    static void sendNotification(String to, String notification){
        String host = System.getenv("SMTP_HOST");
        if(host == null || host.isBlank()){
            System.out.println("[Mail simulated - SMTP_HOST not set] to " + to + ": " + notification);
            return;
        }
        try {
            send(host, to, "Website update", notification);
            System.out.println("[Mail] sent to " + to);
        } catch (Exception e) {
            System.out.println("[Mail] sending to " + to + " failed: " + e.getMessage());
        }
    }

    private static void send(String host, String to, String subject, String body) throws IOException {
        int port = Integer.parseInt(envOr("SMTP_PORT", "465"));
        String user = System.getenv("SMTP_USER");
        String pass = System.getenv("SMTP_PASS");
        String from = envOr("SMTP_FROM", user);
        if(from == null){
            throw new IOException("SMTP_FROM or SMTP_USER must be set");
        }

        Socket plain = (port == 465) ? SSLSocketFactory.getDefault().createSocket(host, port) : new Socket(host, port);
        try (plain) {
            plain.setSoTimeout(15000);
            BufferedReader in = reader(plain);
            BufferedWriter out = writer(plain);
            expect(in, "220");
            command(out, in, "EHLO localhost", "250");
            if(port != 465){
                command(out, in, "STARTTLS", "220");
                Socket tls = ((SSLSocketFactory) SSLSocketFactory.getDefault()).createSocket(plain, host, port, true);
                in = reader(tls);
                out = writer(tls);
                command(out, in, "EHLO localhost", "250");
            }
            if(user != null && pass != null){
                command(out, in, "AUTH LOGIN", "334");
                command(out, in, b64(user), "334");
                command(out, in, b64(pass), "235");
            }
            command(out, in, "MAIL FROM:<" + from + ">", "250");
            command(out, in, "RCPT TO:<" + to + ">", "250");
            command(out, in, "DATA", "354");
            String message = "From: " + from + "\r\n"
                    + "To: " + to + "\r\n"
                    + "Subject: " + subject + "\r\n"
                    + "Content-Type: text/plain; charset=UTF-8\r\n\r\n"
                    + body + "\r\n.";
            command(out, in, message, "250");
            command(out, in, "QUIT", "221");
        }
    }

    private static BufferedReader reader(Socket s) throws IOException {
        return new BufferedReader(new InputStreamReader(s.getInputStream(), StandardCharsets.UTF_8));
    }
    private static BufferedWriter writer(Socket s) throws IOException {
        return new BufferedWriter(new OutputStreamWriter(s.getOutputStream(), StandardCharsets.UTF_8));
    }
    private static String b64(String s){
        return Base64.getEncoder().encodeToString(s.getBytes(StandardCharsets.UTF_8));
    }
    private static String envOr(String name, String fallback){
        String v = System.getenv(name);
        return (v == null || v.isBlank()) ? fallback : v;
    }
    private static void command(BufferedWriter out, BufferedReader in, String line, String code) throws IOException {
        out.write(line + "\r\n");
        out.flush();
        expect(in, code);
    }
    //reads a (possibly multi-line) SMTP answer and checks the status code
    private static void expect(BufferedReader in, String code) throws IOException {
        String line;
        do {
            line = in.readLine();
            if(line == null){
                throw new IOException("connection closed by server");
            }
        } while(line.length() > 3 && line.charAt(3) == '-');
        if(!line.startsWith(code)){
            throw new IOException("unexpected SMTP answer: " + line);
        }
    }
}
