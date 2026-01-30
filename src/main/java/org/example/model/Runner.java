package org.example.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Runner(
        long id,
        String name,
        double price,
        List<String> tags,
        String handicap,
        boolean open
) {}