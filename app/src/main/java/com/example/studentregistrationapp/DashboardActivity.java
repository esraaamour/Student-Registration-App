package com.example.studentregistrationapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.view.View;
import android.widget.TextView;

import com.google.android.material.imageview.ShapeableImageView;


public class DashboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView tvWelcome = findViewById(R.id.tvWelcome);
        ShapeableImageView avatarImg = findViewById(R.id.ivAvatarSmall);

        avatarImg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DashboardActivity.this,ProfileActivity.class);
                startActivity(intent);
            }
        });

        // Get saved data
        SharedPreferences sharedPreferences = getSharedPreferences("StudentData", MODE_PRIVATE);
        String savedName = sharedPreferences.getString("studentName", "Student");

        // Set text dynamically
        tvWelcome.setText(getString(R.string.welcome_message, savedName));
    }
}
