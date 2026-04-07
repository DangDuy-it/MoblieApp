package com.example.trandangduy_n22dccn016.models;

public class Book {
    private String title;
    private String author;
    private String price;
    private int imageRes;

    public Book(String title, String author, String price, int imageRes) {
        this.title = title;
        this.author = author;
        this.price = price;

        this.imageRes = imageRes;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getPrice() { return price; }

    public int getImageRes() { return imageRes; }
}