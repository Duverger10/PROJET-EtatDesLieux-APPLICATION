package org.example.application.data;

import java.util.ArrayList;
import java.util.List;

public class Room {
    private String name;
    private List<Item> items;

    public Room(String name) {
        this.name = name;
        this.items = new ArrayList<>();
    }

    public String getName() { return name; }
    public List<Item> getItems() { return items; }

    public void addItem(Item item) {
        this.items.add(item);
    }
}