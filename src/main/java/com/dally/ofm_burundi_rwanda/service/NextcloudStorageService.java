package com.dally.ofm_burundi_rwanda.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Base64;
import java.util.Optional;

@Service
public class NextcloudStorageService {

    private final HttpClient http = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    @Value("${app.nextcloud.base-url}")
    private String baseUrl;
    @Value("${app.nextcloud.username}")
    private String username;
    @Value("${app.nextcloud.app-password}")
    private String appPassword;
    @Value("${app.nextcloud.root-folder:ofm}")
    private String rootFolder;

    public void upload(String folder, String filename, byte[] data, String contentType) {
        ensureFolder("");
        ensureFolder(folder);

        HttpRequest request = request(folder + "/" + filename)
                .header("Content-Type", contentType != null ? contentType : "application/octet-stream")
                .PUT(HttpRequest.BodyPublishers.ofByteArray(data))
                .build();

        int status = send(request, HttpResponse.BodyHandlers.discarding()).statusCode();
        if (status != 201 && status != 204) {
            throw new IllegalStateException("Nextcloud upload failed, HTTP " + status);
        }
    }

    /** Returns empty if the file does not exist. Caller must close the stream. */
    public Optional<HttpResponse<InputStream>> download(String folder, String filename) {
        HttpRequest request = request(folder + "/" + filename).GET().build();
        HttpResponse<InputStream> response = send(request, HttpResponse.BodyHandlers.ofInputStream());

        if (response.statusCode() == 200) {
            return Optional.of(response);
        }
        closeQuietly(response.body());
        if (response.statusCode() == 404) {
            return Optional.empty();
        }
        throw new IllegalStateException("Nextcloud download failed, HTTP " + response.statusCode());
    }

    public void delete(String folder, String filename) {
        HttpRequest request = request(folder + "/" + filename).DELETE().build();
        int status = send(request, HttpResponse.BodyHandlers.discarding()).statusCode();
        if (status != 204 && status != 404) {
            throw new IllegalStateException("Nextcloud delete failed, HTTP " + status);
        }
    }

    // ---------- helpers ----------

    private void ensureFolder(String relativeFolder) {
        HttpRequest request = request(relativeFolder)
                .method("MKCOL", HttpRequest.BodyPublishers.noBody())
                .build();
        int status = send(request, HttpResponse.BodyHandlers.discarding()).statusCode();
        // 201 = created, 405 = already exists
        if (status != 201 && status != 405) {
            throw new IllegalStateException("Nextcloud MKCOL failed, HTTP " + status);
        }
    }

    private HttpRequest.Builder request(String relativePath) {
        String user = URLEncoder.encode(username, StandardCharsets.UTF_8).replace("+", "%20");
        String root = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
        String url = root + "/remote.php/dav/files/" + user + "/" + rootFolder
                + (relativePath.isEmpty() ? "" : "/" + relativePath);

        String credentials = username + ":" + appPassword;
        return HttpRequest.newBuilder(URI.create(url))
                .timeout(Duration.ofSeconds(30))
                .header("Authorization", "Basic "
                        + Base64.getEncoder().encodeToString(credentials.getBytes(StandardCharsets.UTF_8)));
    }

    private <T> HttpResponse<T> send(HttpRequest request, HttpResponse.BodyHandler<T> handler) {
        try {
            return http.send(request, handler);
        } catch (IOException e) {
            throw new IllegalStateException("Nextcloud request failed", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Nextcloud request interrupted", e);
        }
    }

    private void closeQuietly(InputStream in) {
        try { in.close(); } catch (IOException ignored) { }
    }
}