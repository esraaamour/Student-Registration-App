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
import com.google.android.material.textfield.TextInputLayout;

public class SignUpActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        MaterialButton signupBtn = findViewById(R.id.btnSignup);

        TextInputEditText stIdInputEditText = findViewById(R.id.etStudentId);
        TextInputEditText stNameInputEditText = findViewById(R.id.etStudentName);
        TextInputEditText stEmailInputEditText = findViewById(R.id.etStudentEmail);
        TextInputEditText stMajorInputEditText = findViewById(R.id.etStudentMajor);
        TextInputEditText stPasswordInputEditText = findViewById(R.id.etStudentPassword);

        TextInputLayout txtIdInputLayout = findViewById(R.id.layoutStudentId);
        TextInputLayout txtNameInputLayout = findViewById(R.id.layoutStudentName);
        TextInputLayout txtEmailInputLayout = findViewById(R.id.layoutStudentEmail);
        TextInputLayout txtMajorInputLayout = findViewById(R.id.layoutStudentMajor);
        TextInputLayout txtPasswordInputLayout = findViewById(R.id.layoutStudentPassword);

        TextView signUpTxt = findViewById(R.id.tvHaveAccount);

        signUpTxt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignUpActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

        signupBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String studentId = stIdInputEditText.getText().toString().trim();
                String studentName = stNameInputEditText.getText().toString().trim();
                String studentEmail = stEmailInputEditText.getText().toString().trim();
                String studentMajor = stMajorInputEditText.getText().toString().trim();
                String studentPassword = stPasswordInputEditText.getText().toString().trim();

                // Check empty fields
                if (studentId.isEmpty()) {
                    txtIdInputLayout.setError(getString(R.string.error_student_id));
                    stIdInputEditText.requestFocus();
                    return;
                } else {
                    txtIdInputLayout.setError(null);
                }

                if (studentName.isEmpty()) {
                    txtNameInputLayout.setError(getString(R.string.error_name_required));
                    stNameInputEditText.requestFocus();
                    return;
                } else {
                    txtNameInputLayout.setError(null);
                }

                if (studentEmail.isEmpty()) {
                    txtEmailInputLayout.setError(getString(R.string.error_email_required));
                    stEmailInputEditText.requestFocus();
                    return;
                } else {
                    txtEmailInputLayout.setError(null);
                }

                if (studentMajor.isEmpty()) {
                    txtMajorInputLayout.setError(getString(R.string.error_major_required));
                    stMajorInputEditText.requestFocus();
                    return;
                } else {
                    txtMajorInputLayout.setError(null);
                }

                if (studentPassword.isEmpty()) {
                    txtPasswordInputLayout.setError(getString(R.string.error_password_required));
                    stPasswordInputEditText.requestFocus();
                    return;
                } else {
                    txtPasswordInputLayout.setError(null);
                }

                // Name length validation
                if (studentName.length() < 4) {
                    txtNameInputLayout.setError(getString(R.string.error_name_length));
                    stNameInputEditText.requestFocus();
                    return;
                }

                // Email validation
                if (!android.util.Patterns.EMAIL_ADDRESS.matcher(studentEmail).matches()) {
                    txtEmailInputLayout.setError(getString(R.string.error_invalid_email));
                    stEmailInputEditText.requestFocus();
                    return;
                }

                // Password length validation
                if (studentPassword.length() < 8) {
                    txtPasswordInputLayout.setError(getString(R.string.error_password_length));
                    stPasswordInputEditText.requestFocus();
                    return;
                }

                // Check if Student ID already exists
                SharedPreferences sharedPreferences = getSharedPreferences("StudentData", MODE_PRIVATE);
                String existingId = sharedPreferences.getString("studentId", null);

                if (existingId != null && existingId.equals(studentId)) {
                    txtIdInputLayout.setError(getString(R.string.error_student_id));
                    stIdInputEditText.requestFocus();
                    return;
                }

                // Save data
                SharedPreferences.Editor editor = sharedPreferences.edit();

                editor.putString("studentId", studentId);
                editor.putString("studentName", studentName);
                editor.putString("studentEmail", studentEmail);
                editor.putString("studentMajor", studentMajor);
                editor.putString("studentPassword", studentPassword);

                editor.apply();

                Toast.makeText(SignUpActivity.this, getString(R.string.registration_success), Toast.LENGTH_SHORT).show();
                startActivity(new Intent(SignUpActivity.this, LoginActivity.class));
                finish();
            }
        });
    }
}