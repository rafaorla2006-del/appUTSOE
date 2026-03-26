package com.example.appcursosuveg;

import java.io.Serializable; // Importar la interfaz

public class CourseDomain implements Serializable { // <--- ¡IMPLEMENTAR SERIALIZABLE!

    private  String title;

    private  String owner;

    private double price;

    private double star;

    private String picPath;

    private String videoPath;

    private String description;

    public CourseDomain(String title, String owner, double price, double star, String picPath, String description, String videoPath) {
        this.title = title;
        this.owner = owner;
        this.price = price;
        this.star = star;
        this.picPath = picPath;
        this.description = description;
        this.videoPath = videoPath;
    }

    public String getTitle() {return title; }

    public void setTitle(String title) {this.title = title; }

    public String getOwner() {return owner; }

    public void setOwner(String owner) {this.owner = owner; }

    public double getPrice() {return price; }

    public void  setPrice(double price) {this.price = price; }

    public double getStar() {return  star; }

    public void setStar(double star) {this.star = star; }

    public String getPicPath() { return picPath; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public  void  setPicPath(String picPath) {this.picPath = picPath; }

    public String getVideoPath() { return videoPath; }
    public void setVideoPath(String videoPath) { this.videoPath = videoPath; }
}
