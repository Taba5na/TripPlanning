package com.example.assig_1;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;
import android.graphics.Color;

public class TripDetailsActivity extends AppCompatActivity {

    ImageView imgTrip, btnBack;
    TextView tvTripName, tvStartDate, tvEndDate;
    Spinner spinnerPersons;
    EditText etFullName, etPhone;
    Button btnSubmitTrip;
    CheckBox chBreakfast, chLunch, chDinner, chGuide, chActivities, chEntertainment;


    SharedPrefManager pref;
    int editIndex = -1;  // -1 = add mode, >=1 = edit mode

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_details);

        pref = new SharedPrefManager(this);

        // IDs
        imgTrip = findViewById(R.id.imgTrip);
        btnBack = findViewById(R.id.btnBack);
        tvTripName = findViewById(R.id.tvTripName);
        tvStartDate = findViewById(R.id.tvStartDate);
        tvEndDate = findViewById(R.id.tvEndDate);
        spinnerPersons = findViewById(R.id.spinnerPersons);
        etFullName = findViewById(R.id.etFullName);
        etPhone = findViewById(R.id.etPhone);
        btnSubmitTrip = findViewById(R.id.btnSubmitTrip);

        chBreakfast = findViewById(R.id.chBreakfast);
        chLunch = findViewById(R.id.chLunch);
        chDinner = findViewById(R.id.chDinner);
        chGuide = findViewById(R.id.chGuide);
        chActivities = findViewById(R.id.chActivities);
        chEntertainment = findViewById(R.id.chEntertainment);

        // Spinner
        String[] persons = {"1 Person", "2 Persons", "3 Persons", "4 Persons", "5+"};
        spinnerPersons.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, persons));

        // Check if EDIT MODE
        editIndex = getIntent().getIntExtra("editIndex", -1);

        if (editIndex != -1) {
            loadBookingData(editIndex);
            btnSubmitTrip.setText("Save Changes");
        } else {
            // Get trip name from HomeActivity
            String tripName = getIntent().getStringExtra("tripName");
            setTripInfo(tripName);
            btnSubmitTrip.setText("Submit Trip");
        }

        tvStartDate.setOnClickListener(v -> pickDate(tvStartDate));
        tvEndDate.setOnClickListener(v -> pickDate(tvEndDate));

        btnBack.setOnClickListener(v -> finish());

        btnSubmitTrip.setOnClickListener(v -> {
            if (!validateInputs()) return;

            if (editIndex == -1)
                saveNewBooking();
            else
                saveEditedBooking();

        });
    }

    private void setTripInfo(String tripName) {
        if (tripName == null) tripName = "Trip";
        tvTripName.setText(tripName);

        if (tripName.equals("Paris")) imgTrip.setImageResource(R.drawable.pariss);
        else if (tripName.equals("Dubai")) imgTrip.setImageResource(R.drawable.suadiarabia);
        else if (tripName.equals("Turkey")) imgTrip.setImageResource(R.drawable.turkey);
        else if (tripName.equals("Maldives")) imgTrip.setImageResource(R.drawable.maldives);
    }

    // ---------------------- EDIT MODE DATA ----------------------

    private void loadBookingData(int index) {
        // index is 1-based; getBookings -> list is 0-based
        int idx0 = index - 1;
        if (idx0 < 0) return;

        try {
            Booking b = pref.getBookings().get(idx0);

            setTripInfo(b.tripName);

            tvStartDate.setText(b.startDate);
            tvEndDate.setText(b.endDate);

            etFullName.setText(b.fullname);
            etPhone.setText(b.phone);

            spinnerPersons.setSelection(getSpinnerIndex(spinnerPersons, b.persons));

            if (b.extras != null) {
                if (b.extras.contains("Breakfast")) chBreakfast.setChecked(true);
                if (b.extras.contains("Lunch")) chLunch.setChecked(true);
                if (b.extras.contains("Dinner")) chDinner.setChecked(true);
                if (b.extras.contains("Guide")) chGuide.setChecked(true);
                if (b.extras.contains("Activities")) chActivities.setChecked(true);
                if (b.extras.contains("Entertainment")) chEntertainment.setChecked(true);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            Toast.makeText(this, "Failed to load booking for edit.", Toast.LENGTH_SHORT).show();
        }
    }

    private int getSpinnerIndex(Spinner spinner, String value) {
        if (value == null) return 0;
        for (int i = 0; i < spinner.getCount(); i++)
            if (spinner.getItemAtPosition(i).toString().equals(value))
                return i;
        return 0;
    }

    // ---------------------- SAVE NEW BOOKING ----------------------

    private void saveNewBooking() {

        String extras = collectExtras();

        Booking booking = new Booking(
                tvTripName.getText().toString(),
                tvStartDate.getText().toString(),
                tvEndDate.getText().toString(),
                spinnerPersons.getSelectedItem().toString(),
                extras,
                etFullName.getText().toString(),
                etPhone.getText().toString()
        );

        pref.saveBooking(booking);
        Toast.makeText(this, "Trip booked!", Toast.LENGTH_LONG).show();

        startActivity(new Intent(this, BookingsActivity.class));
        finish();
    }

    // ---------------------- SAVE EDITED BOOKING ----------------------

    private void saveEditedBooking() {
        String extras = collectExtras();

        Booking updated = new Booking(
                tvTripName.getText().toString(),
                tvStartDate.getText().toString(),
                tvEndDate.getText().toString(),
                spinnerPersons.getSelectedItem().toString(),
                extras,
                etFullName.getText().toString(),
                etPhone.getText().toString()
        );

        // updateBooking expects 1-based index
        pref.updateBooking(editIndex, updated);
        Toast.makeText(this, "Booking updated!", Toast.LENGTH_LONG).show();

        startActivity(new Intent(this, BookingsActivity.class));
        finish();
    }

    // ---------------------- HELPERS ----------------------

    private String collectExtras() {
        StringBuilder extra = new StringBuilder();
        if (chBreakfast.isChecked()) extra.append("Breakfast, ");
        if (chLunch.isChecked()) extra.append("Lunch, ");
        if (chDinner.isChecked()) extra.append("Dinner, ");
        if (chGuide.isChecked()) extra.append("Guide, ");
        if (chActivities.isChecked()) extra.append("Activities, ");
        if (chEntertainment.isChecked()) extra.append("Entertainment, ");
        return extra.toString();
    }

    private boolean validateInputs() {
        if (etFullName.getText().toString().trim().isEmpty()) {
            etFullName.setError("Enter your name");
            return false;
        }
        if (etPhone.getText().toString().trim().isEmpty()) {
            etPhone.setError("Enter phone number");
            return false;
        }
        return true;
    }

    private void pickDate(TextView target) {
        final Calendar calendar = Calendar.getInstance();

        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(
                TripDetailsActivity.this,
                (DatePicker view, int y, int m, int d) -> {
                    String dateStr = d + " / " + (m + 1) + " / " + y;
                    target.setText(dateStr);
                },
                year, month, day
        );

        dialog.show();

        dialog.getButton(DatePickerDialog.BUTTON_POSITIVE)
                .setTextColor(Color.parseColor("#FF6F91")); // زهري

        dialog.getButton(DatePickerDialog.BUTTON_NEGATIVE)
                .setTextColor(Color.parseColor("#FF6F91"));
    }



}
