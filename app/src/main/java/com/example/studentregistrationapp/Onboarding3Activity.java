package com.example.studentregistrationapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;


/*
 - Onboarding3Activity
 - This is the third onboarding screen.
 - It contains a "Get Started" button that navigates the user to the SignUpActivity.
 */

public class Onboarding3Activity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding3);

        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) Button btnGetStarted = findViewById(R.id.btnGetStarted);
        btnGetStarted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Onboarding3Activity.this , SignUpActivity.class);
                startActivity(intent);
            }
        });

    }
}
