package com.example.assig_1;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etEmail, etPassword;
    private Button btnLogin;
    private TextView btnSignup;   // ← لأنه TextView في XML
    private SharedPrefManager pref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        pref = new SharedPrefManager(this);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnSignup = findViewById(R.id.btnSignup); // ← الآن يعمل

        btnSignup.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, SignupActivity.class))
        );

        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText() == null ? "" : etEmail.getText().toString().trim();
            String pass = etPassword.getText() == null ? "" : etPassword.getText().toString().trim();

            if (TextUtils.isEmpty(email) || TextUtils.isEmpty(pass)) {
                Toast.makeText(MainActivity.this, "Please enter email and password", Toast.LENGTH_SHORT).show();
                return;
            }

            if (pref.isUserValid(email, pass)) {
                Intent i = new Intent(MainActivity.this, HomeActivity.class);
                i.putExtra("user", email);
                startActivity(i);
                finish();
            } else {
                Toast.makeText(MainActivity.this, "Invalid credentials. Please sign up first.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
