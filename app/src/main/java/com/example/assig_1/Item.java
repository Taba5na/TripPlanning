package com.example.assig_1;


import java.io.Serializable;

public class Item implements Serializable {

    private String title;
    private String details;
    private String date;
    private boolean packing;
    private boolean reminder;

    public Item(String title, String details, String date, boolean packing, boolean reminder) {
        this.title = title;
        this.details = details;
        this.date = date;
        this.packing = packing;
        this.reminder = reminder;
    }

    public String getTitle() { return title; }
    public String getDetails() { return details; }
    public String getDate() { return date; }
    public boolean isPacking() { return packing; }
    public boolean isReminder() { return reminder; }
}
