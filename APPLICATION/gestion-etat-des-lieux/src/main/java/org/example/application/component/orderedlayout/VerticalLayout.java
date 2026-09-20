package org.example.application.component.orderedlayout;

import java.util.ArrayList;
import java.util.List;

public class VerticalLayout {
    private List<Object> components = new ArrayList<>();

    public void setAlignItems(Alignment alignment) {}
    public void setJustifyContentMode(JustifyContentMode mode) {}
    public void setMaxWidth(String width) {}
    public Style getStyle() { return new Style(); }

    public void add(Object... componentsToAdd) {
        for (Object c : componentsToAdd) {
            components.add(c);
        }
    }

    public List<Object> getComponents() { return components; }

    public enum Alignment { CENTER }
    public enum JustifyContentMode { CENTER }
    public static class Style {
        public void set(String property, String value) {}
    }
}