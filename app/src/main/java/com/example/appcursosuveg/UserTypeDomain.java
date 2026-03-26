package com.example.appcursosuveg;

import java.io.Serializable;

public class UserTypeDomain implements Serializable {

    private String title;
    private String description;
    private String image;

    public UserTypeDomain(String title, String description, String image) {
        this.title = title;
        this.description = description;
        this.image = image;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getImage() {
        return image;
    }
}
