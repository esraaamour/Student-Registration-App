package com.example.studentregistrationapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        MaterialButton loginBtn = findViewById(R.id.btnLogin);
        TextInputEditText stIdInputEditText = findViewById(R.id.etStudentId);
        TextInputEditText stPasswordInputEditText = findViewById(R.id.etPassword);
        TextView signUpTxt = findViewById(R.id.noAccount);


        signUpTxt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this,SignUpActivity.class);
                startActivity(intent);
            }
        });

        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String enteredId = stIdInputEditText.getText().toString().trim();
                String enteredPassword = stPasswordInputEditText.getText().toString().trim();

                // -------- Input Validation --------
                // Prevent further processing if inputs are invalid

                if (enteredId.isEmpty()) {
                    stIdInputEditText.setError(getString(R.string.error_login_id));
                    stIdInputEditText.requestFocus();
                    return;
                }

                if(enteredPassword.isEmpty()){
                    stPasswordInputEditText.setError(getString(R.string.error_login_password));
                    stPasswordInputEditText.requestFocus();
                    return;
                }

                if(enteredPassword.length() < 6){
                    stPasswordInputEditText.setError("Password must be at least 6 characters");
                    stPasswordInputEditText.requestFocus();
                    return;
                }

                // Read saved data
                SharedPreferences sharedPreferences = getSharedPreferences("StudentData", MODE_PRIVATE);

                String savedId = sharedPreferences.getString("studentId", null);
                String savedPassword = sharedPreferences.getString("studentPassword", null);

                // Check if user exists
                if(savedId == null || savedPassword == null){
                    Toast.makeText(LoginActivity.this, getString(R.string.toast_no_user), Toast.LENGTH_SHORT).show();
                    return;
                }

                // Compare data
                if(enteredId.equals(savedId) && enteredPassword.equals(savedPassword)){

                    Toast.makeText(LoginActivity.this, getString(R.string.toast_login_success), Toast.LENGTH_SHORT).show();

                    // Go to Dashboard
                    Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                    startActivity(intent);
                    finish();

                } else {
                    Toast.makeText(LoginActivity.this, getString(R.string.toast_invalid_credentials), Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}