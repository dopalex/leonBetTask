package org.example.printer;

import org.example.model.League;
import org.example.model.Event;
import org.example.model.Market;
import org.example.model.Runner;
import org.example.model.Competitor;
import org.example.util.TimeUtil;
import java.util.List;

public class ConsolePrinter {
    public void printLeague(League league, List<Event> events) {
        System.out.println("\n" + league.sportName() + ", " + league.name());

        for (Event e : events) {
            System.out.println(
                    getTeam(e, "HOME") + " - " + getTeam(e, "AWAY") + ", "
                            + TimeUtil.toUtc(e.kickoff()) + ", " + e.id()
            );
            if (e.markets() == null) continue;
            for (Market market : e.markets()) {
                if (!market.open() || market.runners() == null) continue;
                System.out.println(" " + market.name());
                for (Runner runner : market.runners()) {
                    if (!runner.open()) continue;
                    System.out.println("  " + runner.name() + ", " + runner.price() + ", " + runner.id());
                }
            }
        }
    }

    private String getTeam(Event e, String side) {
        return e.competitors().stream()
                .filter(c -> side.equals(c.homeAway()))
                .findFirst()
                .map(Competitor::name)
                .orElse("?");
    }
}
