package com.example.assig_1;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.widget.TextView;
import android.view.View;

public class HomeActivity extends AppCompatActivity {

    private CardView cardTrip1, cardTrip2, cardTrip3, cardTrip4, cardAddTrip;
    private Button btnLogout;
    private TextView tvWelcomeUser;
    private EditText etSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // find views
        cardTrip1 = findViewById(R.id.cardTrip1);
        cardTrip2 = findViewById(R.id.cardTrip2);
        cardTrip3 = findViewById(R.id.cardTrip3);
        cardTrip4 = findViewById(R.id.cardTrip4);
        cardAddTrip = findViewById(R.id.cardAddTrip);

        btnLogout = findViewById(R.id.btnLogout);
        tvWelcomeUser = findViewById(R.id.tvWelcomeUser);
        etSearch = findViewById(R.id.etSearch);

        Button btnBookings = findViewById(R.id.btnBookings);

        cardAddTrip.setOnClickListener(v -> showAddTripDialog());

        String user = getIntent().getStringExtra("user");
        if (user == null) user = "User";
        tvWelcomeUser.setText("Welcome " + user);

        cardTrip1.setOnClickListener(v -> openTrip("Paris"));
        cardTrip2.setOnClickListener(v -> openTrip("Dubai"));
        cardTrip3.setOnClickListener(v -> openTrip("Turkey"));
        cardTrip4.setOnClickListener(v -> openTrip("Maldives"));

        btnBookings.setOnClickListener(v ->
                startActivity(new Intent(HomeActivity.this, BookingsActivity.class))
        );

        btnLogout.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, MainActivity.class));
            finish();
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { filterCards(s.toString()); }
            @Override public void afterTextChanged(Editable s) {}
        });
    }

    // ---------------- ADD NEW TRIP (+ BUTTON) ----------------

    private void showAddTripDialog() {

        EditText input = new EditText(this);
        input.setHint("Enter trip name");
        input.setPadding(40, 30, 40, 30);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Add New Trip")
                .setView(input)
                .setPositiveButton("Add", null)     // نخليها null عشان نقدر نغير اللون بعد show()
                .setNegativeButton("Cancel", null)
                .create();

        dialog.show();

        dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setTextColor(Color.parseColor("#F2A6D8"));

        dialog.getButton(AlertDialog.BUTTON_NEGATIVE)
                .setTextColor(Color.parseColor("#D94F8F"));

        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String name = input.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(this, "Enter a valid name", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent i = new Intent(HomeActivity.this, TripDetailsActivity.class);
            i.putExtra("tripName", name);
            startActivity(i);

            dialog.dismiss();
        });
    }


    private void openTrip(String tripName) {
        Intent i = new Intent(HomeActivity.this, TripDetailsActivity.class);
        i.putExtra("tripName", tripName);
        startActivity(i);
    }


    private void filterCards(String q) {
        String qLower = q.trim().toLowerCase();

        TextView t1 = findViewById(R.id.tvTrip1);
        TextView t2 = findViewById(R.id.tvTrip2);
        TextView t3 = findViewById(R.id.tvTrip3);
        TextView t4 = findViewById(R.id.tvTrip4);

        setCardVisible(cardTrip1, t1.getText().toString(), qLower);
        setCardVisible(cardTrip2, t2.getText().toString(), qLower);
        setCardVisible(cardTrip3, t3.getText().toString(), qLower);
        setCardVisible(cardTrip4, t4.getText().toString(), qLower);
    }

    private void setCardVisible(View card, String title, String qLower) {
        if (qLower.isEmpty()) {
            card.setVisibility(View.VISIBLE);
            return;
        }

        boolean match = title.toLowerCase().contains(qLower);
        card.setVisibility(match ? View.VISIBLE : View.GONE);
    }
}
