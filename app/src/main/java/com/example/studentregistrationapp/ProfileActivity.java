package com.example.studentregistrationapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class ProfileActivity extends AppCompatActivity {

    TextInputEditText name, id, email, major;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        name = findViewById(R.id.profileName);
        id = findViewById(R.id.profileId);
        email = findViewById(R.id.profileEmail);
        major = findViewById(R.id.profileMajor);

        MaterialButton logoutBtn = findViewById(R.id.btnLogout);

        SharedPreferences sharedPreferences = getSharedPreferences("StudentData", MODE_PRIVATE);

        String studentName = sharedPreferences.getString("studentName", "");
        String studentId = sharedPreferences.getString("studentId", "");
        String studentEmail = sharedPreferences.getString("studentEmail", "");
        String studentMajor = sharedPreferences.getString("studentMajor", "");

        name.setText(studentName);
        id.setText(studentId);
        email.setText(studentEmail);
        major.setText(studentMajor);

        logoutBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}