package org.example.application.component.select;

public class Select<T> {
    private String label;
    private T value;
    private ValueChangeListener<T> listener;

    public void setLabel(String label) { this.label = label; }
    public void setItems(T... items) {}
    public void setWidthFull() {}

    public T getValue() { return value; }

    public void setValue(T value) {
        this.value = value;
        // Si quelqu'un écoute le changement, on déclenche l'événement
        if (this.listener != null) {
            this.listener.onValueChange(new ValueChangeEvent<>(this, value));
        }
    }

    // 🌟 LA MÉTHODE MANQUANTE : Permet d'ajouter l'écouteur (la lambda)
    public void addValueChangeListener(ValueChangeListener<T> listener) {
        this.listener = listener;
    }

    // Interfaces outils pour reproduire le comportement de Vaadin
    public interface ValueChangeListener<T> {
        void onValueChange(ValueChangeEvent<T> event);
    }

    public static class ValueChangeEvent<T> {
        private final Select<T> source;
        private final T value;

        public ValueChangeEvent(Select<T> source, T value) {
            this.source = source;
            this.value = value;
        }

        public T getValue() { return value; }
    }
}