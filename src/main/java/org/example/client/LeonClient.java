package org.example.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.model.Event;
import org.example.util.UrlUtil;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.example.util.UrlUtil.EVENTS_URL;

public class LeonClient {
    private final HttpClient client;
    private final ObjectMapper mapper;


    public LeonClient() {
        this.client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(30))
                .build();
        this.mapper = new ObjectMapper();
    }

    public JsonNode getSports()  {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(UrlUtil.SPORTS_URL))
                .timeout(Duration.ofSeconds(60))
                .header("Accept", "application/json")
                .header("User-Agent", "Mozilla/5.0")
                .GET()
                .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                throw new RuntimeException(
                        "Failed to fetch sports. HTTP " + response.statusCode()
                );
            }
            return mapper.readTree(response.body());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Failed to fetch sports", e);
        }
    }

    public List<Event> getEvents(long leagueId) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(String.format(EVENTS_URL, leagueId)))
                .timeout(Duration.ofSeconds(90))
                .header("Accept", "application/json")
                .header("User-Agent", "Mozilla/5.0")
                .GET()
                .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                throw new RuntimeException("HTTP " + response.statusCode());
            }

            JsonNode root = mapper.readTree(response.body());
            JsonNode nodeEvents = root.path("events");

            List<Event> result = new ArrayList<>();
            if (nodeEvents != null && nodeEvents.isArray()) {
                for (JsonNode nodeEvent : nodeEvents) {
                    result.add(mapper.treeToValue(nodeEvent, Event.class));
                }
            }
            return result;
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Failed to fetch events for league " + leagueId, e);
        }
    }
}
