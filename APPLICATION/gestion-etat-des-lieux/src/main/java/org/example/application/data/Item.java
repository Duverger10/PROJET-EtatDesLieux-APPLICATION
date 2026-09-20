package org.example.application.data;

public class Item {
    private String name;
    private String state;
    private String comment;
    private String photoPath;

    public Item(String name) {
        this.name = name;
        this.state = "Bon";
        this.comment = "";
        this.photoPath = "";
    }

    // Getters et Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public String getPhotoPath() { return photoPath; }
    public void setPhotoPath(String photoPath) { this.photoPath = photoPath; }
}