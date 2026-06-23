package com.example.cruid;

public class Task {
    private int id;
    private String title;
    private String description;

    //Konstruktor untuk tambah data (Tanpa ID karena auto Increment)
    public Task(String title, String description){
        this.title=title;
        this.description=description;
    }

    //Konstruktor untuk ambil/edit data (dengan ID)
    public Task (int id,String title, String description){
        this.id=id;
        this.title=title;
        this.description=description;
    }

    //getter dan setter

    public int getId() {return id; }

    public void setId(int id) {this.id = id; }

    public String getTitle() {return title; }

    public void setTitle(String title) {this.title = title; }

    public String getDescription() {return description;}

    public void setDescription(String description) {this.description = description;}
}