package com.example.rating_bar;

import android.os.Bundle;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    RatingBar ratingBar;
    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ratingBar = findViewById(R.id.ratingBar);
        txtResult = findViewById(R.id.txtResult);

        ratingBar.setOnRatingBarChangeListener((ratingBar, rating, fromUser) -> {
            txtResult.setText("Rating: " + rating);
        });
    }
}