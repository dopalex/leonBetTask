package org.example.service;

import com.fasterxml.jackson.databind.JsonNode;
import org.example.client.LeonClient;
import org.example.model.Event;
import org.example.model.League;
import org.example.model.Region;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class EventService {
    private final LeonClient client;

    public EventService(LeonClient client) {
        this.client = client;
    }

    public List<League> getTopLeague(Set<String> namesSport) {
        JsonNode sports = client.getSports();
        List<League> leagues = new ArrayList<>();
        for (JsonNode sportNode : sports) {
            if (namesSport.contains(sportNode.get("name").asText())) {
                for (JsonNode regionNode : sportNode.get("regions")) {
                    for (JsonNode leagueNode : regionNode.get("leagues")) {
                        if (leagueNode.get("top").asBoolean()) {
                            leagues.add(new League(
                                    leagueNode.get("id").asLong(),
                                    leagueNode.get("name").asText(),
                                    sportNode.get("name").asText(),
                                    new Region(regionNode.get("id").asLong(), regionNode.get("name").asText())
                            ));
                        }
                    }
                }
            }
        }
        return leagues;
    }

    public List<Event> getFirstTwoEvents(League league) {
        return client.getEvents(league.id()).stream()
                .filter(Event::open)
                .filter(e -> e.competitors() != null && e.competitors().size() >= 2)
                .sorted(Comparator.comparingLong(Event::kickoff))
                .limit(2)
                .toList();
    }
}
