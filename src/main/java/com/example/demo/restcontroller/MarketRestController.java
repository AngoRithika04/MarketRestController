package com.example.demo.restcontroller;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/market/1.0")
public class MarketRestController {

    // Inner static class so it can be used in static context
    public static class Market {
        private long id;
        private String equity;
        private long price;

        public Market(long id, String equity, long price) {
            this.id = id;
            this.equity = equity;
            this.price = price;
        }

        // Getters (needed for JSON serialization)
        public long getId() { return id; }
        public String getEquity() { return equity; }
        public long getPrice() { return price; }
    }

    // Hardcoded list of equities
    private static final List<Market> equities = new ArrayList<>(
            List.of(
                    new Market(1, "INFOSYS", 1700),
                    new Market(2, "HSSC", 1200),
                    new Market(3, "TCS", 3100)
            )
    );

    // Sequence counter for new IDs
    private static long id = 3;

    @GetMapping("/hello")
    public String welcome() {
        return "Hello from Spring Boot day 02";
    }

    @GetMapping("/equities")
    public List<Market> getEquities() {
        return equities;
    }

    @GetMapping("/equities/{id}")
    public Market getEquityById(@PathVariable long id) {
        return equities.stream()
                .filter(market -> market.getId() == id)
                .findFirst()
                .orElse(null);
    }


    @PostMapping("/equities")
    public Market addNewEquity(@RequestBody Market m) {
        System.out.println(m.getEquity() + " " + m.getPrice());
        id++;
        Market newM = new Market(id, m.getEquity(), m.getPrice());
        equities.add(newM);
        return newM;
    }
}
