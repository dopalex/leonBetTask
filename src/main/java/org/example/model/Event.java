package org.example.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Event(
        long id,
        String name,
        long kickoff,
        boolean open,
        String status,
        List<Competitor> competitors,
        League league,
        List<Market> markets
) {}