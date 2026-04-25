package com.example.livestockmanagementsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        LinearLayout farmerBtn = findViewById(R.id.roleFarmer);
        LinearLayout vetBtn = findViewById(R.id.roleVet);
        LinearLayout adminBtn = findViewById(R.id.roleAdmin);
        Button registerBtn = findViewById(R.id.btnRegister);

        // Logic for Farmer Selection
        if (farmerBtn != null) {
            farmerBtn.setOnClickListener(v -> navigateToLogin("farmer"));
        }

        // Logic for Veterinary Officer Selection
        if (vetBtn != null) {
            vetBtn.setOnClickListener(v -> navigateToLogin("veterinary_officer"));
        }

        // Logic for Admin Selection
        if (adminBtn != null) {
            adminBtn.setOnClickListener(v -> navigateToLogin("administrator"));
        }

        // Logic for Registration
        if (registerBtn != null) {
            registerBtn.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
                startActivity(intent);
            });
        }
    }

    private void navigateToLogin(String roleType) {
        Intent intent = new Intent(MainActivity.this, LoginActivity.class);
        intent.putExtra("SELECTED_ROLE", roleType);
        startActivity(intent);
    }
}
