package com.example.assig_1;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class SignupActivity extends AppCompatActivity {

    private TextInputEditText etSignEmail, etSignPassword;
    private Button btnCreateAccount;
    private SharedPrefManager pref;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        pref = new SharedPrefManager(this);

        etSignEmail = findViewById(R.id.etSignEmail);
        etSignPassword = findViewById(R.id.etSignPassword);
        btnCreateAccount = findViewById(R.id.btnCreateAccount);

        btnCreateAccount.setOnClickListener(v -> {
            String email = etSignEmail.getText() == null ? "" : etSignEmail.getText().toString().trim();
            String pass = etSignPassword.getText() == null ? "" : etSignPassword.getText().toString().trim();

            if (TextUtils.isEmpty(email) || TextUtils.isEmpty(pass)) {
                Toast.makeText(SignupActivity.this, "Enter email and password", Toast.LENGTH_SHORT).show();
                return;
            }

            if (pref.saveUser(email, pass)) {
                Toast.makeText(SignupActivity.this, "Account created!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(SignupActivity.this, MainActivity.class));
                finish();
            }
        });
    }
}
