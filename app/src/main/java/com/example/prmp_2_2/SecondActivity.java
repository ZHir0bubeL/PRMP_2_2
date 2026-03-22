package com.example.prmp_2_2;

import android.os.Bundle;

import android.app.Activity;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private TextView txtTimeResult;

    private final ActivityResultLauncher<Intent> mStartForResult = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK) {
                    Intent data = result.getData();
                    if (data != null) {
                        String time = data.getStringExtra("time_key");
                        txtTimeResult.setText("Кот записан на: " + time);
                        Toast.makeText(this, "Время приёма успешно получено!", Toast.LENGTH_SHORT).show();
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        txtTimeResult = findViewById(R.id.txtTimeResult);
        TextView txtOwnerInfo = findViewById(R.id.txtOwnerInfo);
        Button btnPickTime = findViewById(R.id.btnPickTime);

        String fname = getIntent().getStringExtra("fname");
        String lname = getIntent().getStringExtra("lname");
        txtOwnerInfo.setText("Владелец: " + fname + " " + lname);

        btnPickTime.setOnClickListener(v -> {
            Intent intent = new Intent(SecondActivity.this, ThirdActivity.class);
            mStartForResult.launch(intent);
        });
    }
}