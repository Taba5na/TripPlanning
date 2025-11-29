package com.example.assig_1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class GetStartedActivity extends AppCompatActivity {

    Button btnStartSignup, btnStartSignin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_get_started);

        btnStartSignup = findViewById(R.id.btnStartSignup);
        btnStartSignin = findViewById(R.id.btnStartSignin);

        btnStartSignup.setOnClickListener(v ->
                startActivity(new Intent(GetStartedActivity.this, SignupActivity.class))
        );

        btnStartSignin.setOnClickListener(v ->
                startActivity(new Intent(GetStartedActivity.this, MainActivity.class))
        );
    }
}
