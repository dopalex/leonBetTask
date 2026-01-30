package org.example;

import org.example.client.LeonClient;
import org.example.model.*;
import org.example.printer.ConsolePrinter;
import org.example.service.EventService;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        List<Future<List<Event>>> futures = new ArrayList<>();

        LeonClient client = new LeonClient();
        EventService service = new EventService(client);
        ConsolePrinter printer = new ConsolePrinter();

        Set<String> sports = Set.of("Football", "Tennis", "Ice Hockey", "Basketball");

        List<League> leagues = service.getTopLeague(sports);

        for (League league : leagues) {
            Future<List<Event>> future = executor.submit(() ->
                    service.getFirstTwoEvents(league));
            futures.add(future);
        }

        for (int i = 0; i <leagues.size(); i++) {
            List<Event> events = futures.get(i).get();
            if (!events.isEmpty()) {
                printer.printLeague(leagues.get(i), events);
            }
        }

        executor.shutdown();
    }
}
