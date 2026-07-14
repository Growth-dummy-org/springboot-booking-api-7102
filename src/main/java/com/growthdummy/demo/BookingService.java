package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Booking> items = new ArrayList<>();
    private long seq = 0;

    public List<Booking> findAll() {
        return items;
    }

    public Booking create(String name) {
        Booking item = new Booking(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Booking item) {
        System.out.println("created booking " + item.getId());
    }
}
