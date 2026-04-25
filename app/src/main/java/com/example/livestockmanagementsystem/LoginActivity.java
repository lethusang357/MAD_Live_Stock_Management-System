package com.example.livestockmanagementsystem;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        String selectedRole = getIntent().getStringExtra("SELECTED_ROLE");
        // Use selectedRole as needed
    }
}
