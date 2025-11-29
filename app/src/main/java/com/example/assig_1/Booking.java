package com.example.assig_1;

import java.io.Serializable;

public class Booking implements Serializable {
    public String tripName;
    public String startDate;
    public String endDate;
    public String persons;
    public String extras;
    public String fullname;
    public String phone;

    public Booking(String tripName, String startDate, String endDate, String persons,
                   String extras, String fullname, String phone) {
        this.tripName = tripName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.persons = persons;
        this.extras = extras;
        this.fullname = fullname;
        this.phone = phone;
    }
}
