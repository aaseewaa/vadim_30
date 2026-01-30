package com.example.demo3;

public class Group {
    private int id;
    private String name;
    public Group(){}
    public Group(int id,String name){
        this.id = id;
        this.name = name;
    }
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    public void setName(String name) {this.name = name;}
    public String getName() {return name;}
}
