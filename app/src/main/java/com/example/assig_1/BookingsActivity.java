package com.example.assig_1;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class BookingsActivity extends AppCompatActivity {

    RecyclerView recycler;
    SharedPrefManager pref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bookings);

        recycler = findViewById(R.id.recyclerBookings);
        pref = new SharedPrefManager(this);

        loadBookings();
    }

    private void loadBookings() {
        List<Booking> list = pref.getBookings();
        BookingAdapter adapter = new BookingAdapter(this, list);

        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);
    }
}
