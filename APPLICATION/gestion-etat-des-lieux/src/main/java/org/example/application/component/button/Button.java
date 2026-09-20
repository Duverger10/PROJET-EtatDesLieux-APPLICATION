package org.example.application.component.button;

public class Button {
    private String text;
    private ClickListener listener;

    public Button(String text) { this.text = text; }
    public void addThemeVariants(ButtonVariant... variants) {}
    public void setWidthFull() {}
    public void getStyle() { new org.example.application.component.orderedlayout.VerticalLayout.Style(); }

    public void addClickListener(ClickListener listener) { this.listener = listener; }
    public void click() { if (listener != null) listener.onClick(this); }

    public interface ClickListener { void onClick(Button button); }
}