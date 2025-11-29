package com.example.assig_1;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.ArrayList;
import java.util.List;

public class SharedPrefManager {

    private static final String USER_PREF = "USER_PREFS";
    private static final String BOOKING_PREF = "BOOKINGS_PREF";

    private static final String KEY_EMAIL = "key_email";
    private static final String KEY_PASS = "key_pass";

    private SharedPreferences userPrefs;
    private Context context;

    public SharedPrefManager(Context ctx) {
        this.context = ctx;
        userPrefs = ctx.getSharedPreferences(USER_PREF, Context.MODE_PRIVATE);
    }

    // user
    public boolean saveUser(String email, String pass) {
        SharedPreferences.Editor e = userPrefs.edit();
        e.putString(KEY_EMAIL, email);
        e.putString(KEY_PASS, pass);
        return e.commit();
    }

    public boolean isUserValid(String email, String pass) {
        String savedEmail = userPrefs.getString(KEY_EMAIL, null);
        String savedPass = userPrefs.getString(KEY_PASS, null);
        return savedEmail != null && savedPass != null &&
                savedEmail.equals(email) && savedPass.equals(pass);
    }

    // save booking (append)
    public void saveBooking(Booking b) {
        SharedPreferences prefs = context.getSharedPreferences(BOOKING_PREF, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        int count = prefs.getInt("count", 0);
        count++;

        editor.putString("tripName_" + count, b.tripName);
        editor.putString("startDate_" + count, b.startDate);
        editor.putString("endDate_" + count, b.endDate);
        editor.putString("persons_" + count, b.persons);
        editor.putString("extras_" + count, b.extras);
        editor.putString("fullname_" + count, b.fullname);
        editor.putString("phone_" + count, b.phone);

        editor.putInt("count", count);
        editor.apply();
    }

    // update booking at index (1-based)
    public void updateBooking(int index, Booking b) {
        SharedPreferences prefs = context.getSharedPreferences(BOOKING_PREF, Context.MODE_PRIVATE);
        if (index <= 0) return;
        int count = prefs.getInt("count", 0);
        if (index > count) return;

        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("tripName_" + index, b.tripName);
        editor.putString("startDate_" + index, b.startDate);
        editor.putString("endDate_" + index, b.endDate);
        editor.putString("persons_" + index, b.persons);
        editor.putString("extras_" + index, b.extras);
        editor.putString("fullname_" + index, b.fullname);
        editor.putString("phone_" + index, b.phone);
        editor.apply();
    }

    public void deleteBooking(int index) {
        SharedPreferences prefs = context.getSharedPreferences(BOOKING_PREF, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        int count = prefs.getInt("count", 0);
        if (count <= 0) return;
        if (index < 1 || index > count) return;

        for (int i = index; i < count; i++) {
            editor.putString("tripName_" + i, prefs.getString("tripName_" + (i + 1), ""));
            editor.putString("startDate_" + i, prefs.getString("startDate_" + (i + 1), ""));
            editor.putString("endDate_" + i, prefs.getString("endDate_" + (i + 1), ""));
            editor.putString("persons_" + i, prefs.getString("persons_" + (i + 1), ""));
            editor.putString("extras_" + i, prefs.getString("extras_" + (i + 1), ""));
            editor.putString("fullname_" + i, prefs.getString("fullname_" + (i + 1), ""));
            editor.putString("phone_" + i, prefs.getString("phone_" + (i + 1), ""));
        }

        editor.putInt("count", count - 1);
        editor.apply();
    }

    // get all bookings
    public List<Booking> getBookings() {
        SharedPreferences prefs = context.getSharedPreferences(BOOKING_PREF, Context.MODE_PRIVATE);
        List<Booking> list = new ArrayList<>();

        int count = prefs.getInt("count", 0);
        if (count == 0) return list;

        for (int i = 1; i <= count; i++) {
            String trip = prefs.getString("tripName_" + i, null);
            if (trip == null) continue;

            Booking b = new Booking(
                    trip,
                    prefs.getString("startDate_" + i, ""),
                    prefs.getString("endDate_" + i, ""),
                    prefs.getString("persons_" + i, ""),
                    prefs.getString("extras_" + i, ""),
                    prefs.getString("fullname_" + i, ""),
                    prefs.getString("phone_" + i, "")
            );
            list.add(b);
        }
        return list;
    }
}
