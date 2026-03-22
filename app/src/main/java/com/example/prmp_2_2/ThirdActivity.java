package com.example.prmp_2_2;

import android.os.Bundle;

import android.app.Activity;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        EditText editTime = findViewById(R.id.editTime);
        Button btnOk = findViewById(R.id.btnOk);

        btnOk.setOnClickListener(v -> {
            String resultTime = editTime.getText().toString();

            Intent returnIntent = new Intent();
            returnIntent.putExtra("time_key", resultTime);

            setResult(Activity.RESULT_OK, returnIntent);
            finish();
        });
    }
}