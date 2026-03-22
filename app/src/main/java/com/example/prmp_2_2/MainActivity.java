package com.example.prmp_2_2;

import android.os.Bundle;

import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText editFirstName = findViewById(R.id.editFirstName);
        EditText editLastName = findViewById(R.id.editLastName);
        Button btnNext = findViewById(R.id.btnNext);
        Button btnFragments = findViewById(R.id.btnGoToFragments);

        btnNext.setOnClickListener(v -> {
            String fname = editFirstName.getText().toString();
            String lname = editLastName.getText().toString();

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("fname", fname);
            intent.putExtra("lname", lname);
            startActivity(intent);
        });

        btnFragments.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FragmentActivity.class);
            startActivity(intent);
        });
    }
}