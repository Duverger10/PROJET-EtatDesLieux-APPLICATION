package org.example.application.component.textfield;

public class TextField {
    private String label;
    private String placeholder;
    private String value = "";
    private ValueChangeListener listener;

    public TextField(String label) { this.label = label; }
    public void setPlaceholder(String placeholder) { this.placeholder = placeholder; }
    public void setWidthFull() {}
    public boolean isEmpty() { return value == null || value.trim().isEmpty(); }

    public String getValue() { return value; }

    public void setValue(String value) {
        this.value = value;
        if (this.listener != null) {
            this.listener.onValueChange(new ValueChangeEvent(this, value));
        }
    }

    // 🌟 MÉTHODE AJOUTÉE : Pour écouter la saisie des commentaires/observations
    public void addValueChangeListener(ValueChangeListener listener) {
        this.listener = listener;
    }

    public interface ValueChangeListener {
        void onValueChange(ValueChangeEvent event);
    }

    public static class ValueChangeEvent {
        private final TextField source;
        private final String value;

        public ValueChangeEvent(TextField source, String value) {
            this.source = source;
            this.value = value;
        }

        public String getValue() { return value; }
    }
}