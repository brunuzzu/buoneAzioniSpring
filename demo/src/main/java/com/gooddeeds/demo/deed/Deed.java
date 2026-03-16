package com.gooddeeds.demo.deed;

import java.sql.Blob;
import java.time.LocalDate;
import java.util.List;

import org.hibernate.mapping.Join;

import com.gooddeeds.demo.user.AppUser;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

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
    @ElementCollection
    private List<String> sentiment;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private AppUser user;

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

    public List<String> getSentiment() {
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

    public void setSentiment(List<String> sentiment) {
        this.sentiment = sentiment;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
