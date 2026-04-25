package com.example.livestockmanagementsystem;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private AutoCompleteTextView roleDropdown;
    private EditText etFullName, etPhone, etPassword;
    private Button btnRegister;
    private TextView tvLoginLink;
    private String selectedRole = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.registration_form);

        // Initialize views
        roleDropdown = findViewById(R.id.roleDropdown);
        etFullName = findViewById(R.id.etFullName);
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        btnRegister = findViewById(R.id.btnRegister);
        tvLoginLink = findViewById(R.id.tvLoginLink);

        // Setup the Adapter for Role Selection
        String[] roles = {"Farmer", "Veterinary Officer", "Administrator"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.dropdown_item,
                roles
        );

        if (roleDropdown != null) {
            roleDropdown.setAdapter(adapter);
            roleDropdown.setOnItemClickListener((parent, view, position, id) -> {
                selectedRole = parent.getItemAtPosition(position).toString();
                Toast.makeText(this, "Selected: " + selectedRole, Toast.LENGTH_SHORT).show();
            });
        }

        // Register Button Logic
        if (btnRegister != null) {
            btnRegister.setOnClickListener(v -> {
                String fullName = etFullName.getText().toString().trim();
                String phone = etPhone.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                if (selectedRole.isEmpty()) {
                    roleDropdown.setError("Please select a role");
                } else if (fullName.isEmpty()) {
                    etFullName.setError("Please enter your name");
                } else if (phone.isEmpty()) {
                    etPhone.setError("Please enter your phone number");
                } else if (password.isEmpty()) {
                    etPassword.setError("Please enter a password");
                } else {
                    // Proceed with registration logic
                    Toast.makeText(this, "Registering " + fullName + " as " + selectedRole, Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        }

        if (tvLoginLink != null) {
            tvLoginLink.setOnClickListener(v -> {
                // Navigate to Login (assuming LoginActivity exists)
                finish();
            });
        }
    }
}
