package com.gooddeeds.demo.deed;

import java.sql.Blob;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Deed {
    @Id
    @GeneratedValue
    private Long id;
    private String title;
    private String description;
    private LocalDate date;
    private boolean isCompleted;
    private Blob image;
    private int points;
    private String category;
    private String[] sentiment;

    public Deed() {
    }

    public Deed(String title, String description, LocalDate date, boolean isCompleted) {
        this.title = title;
        this.description = description;
        this.date = date;
        this.isCompleted = isCompleted;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDate() {
        return date;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public Blob getImage() {
        return image;
    }

    public int getPoints() {
        return points;
    }

    public String getCategory() {
        return category;
    }

    public String[] getSentiment() {
        return sentiment;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setCompleted(boolean isCompleted) {
        this.isCompleted = isCompleted;
    }

    public void setImage(Blob image) {
        this.image = image;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setSentiment(String[] sentiment) {
        this.sentiment = sentiment;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
