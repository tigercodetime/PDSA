package com.tasc.travelapi.model;

public class Place {
    private Long id;
    private String name;
    private String country;
    private String imageUrl;
    private double rating;

    public Place() {
    }

    public Place(Long id, String name, String country, String imageUrl, double rating) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.imageUrl = imageUrl;
        this.rating = rating;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }
}
