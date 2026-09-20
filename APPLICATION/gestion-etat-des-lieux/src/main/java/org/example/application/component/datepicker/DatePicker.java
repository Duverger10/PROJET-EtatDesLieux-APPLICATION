package org.example.application.component.datepicker;

import java.time.LocalDate;

public class DatePicker {
    private String label;
    private LocalDate value;

    public DatePicker(String label) { this.label = label; }
    public void setValue(LocalDate value) { this.value = value; }
    public void setWidthFull() {}
    public LocalDate getValue() { return value; }
}