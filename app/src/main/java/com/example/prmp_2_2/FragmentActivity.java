package com.example.prmp_2_2;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class FragmentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fragment);

        findViewById(R.id.btn1).setOnClickListener(v -> replaceFrag(new CatFragment1()));
        findViewById(R.id.btn2).setOnClickListener(v -> replaceFrag(new CatFragment2()));
        findViewById(R.id.btn3).setOnClickListener(v -> replaceFrag(new CatFragment3()));
    }

    private void replaceFrag(Fragment f) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.main_fragment_container, f)
                .commit();
    }
}