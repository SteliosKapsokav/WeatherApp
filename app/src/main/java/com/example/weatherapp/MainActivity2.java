package com.example.weatherapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        Intent intent = getIntent();
        TextView txtGreeting = findViewById(R.id.txtGreeting);
        String location = intent.getStringExtra("location");
        txtGreeting.setText("Temperature for "+location+ ":");
        Bundle bundle = new Bundle();
        bundle.putString("location", location);
        WeatherFragment fragment = new WeatherFragment();
        fragment.setArguments(bundle);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment2, fragment, "anyTagName").commit();
    }
}