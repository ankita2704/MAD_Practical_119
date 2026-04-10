package com.example.camera_rating;

import android.os.Bundle;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import android.provider.MediaStore;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.content.Intent;
import android.graphics.Bitmap;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Button cameraBtn, submitBtn;
    ImageView photo;
    RatingBar ratingBar;

    ActivityResultLauncher<Intent> cameraLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cameraBtn = findViewById(R.id.cameraBtn);
        submitBtn = findViewById(R.id.submitBtn);
        photo = findViewById(R.id.photo);
        ratingBar = findViewById(R.id.ratingBar);

        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {
                        Intent data = result.getData();
                        if (data != null && data.getExtras() != null) {
                            Bitmap image = (Bitmap) data.getExtras().get("data");
                            photo.setImageBitmap(image);
                        }
                    }
                });

        cameraBtn.setOnClickListener(v -> {
            Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            cameraLauncher.launch(cameraIntent);
        });

        submitBtn.setOnClickListener(v -> {
            float rating = ratingBar.getRating();
            Toast.makeText(this,
                    "Score: " + rating + " out of 5",
                    Toast.LENGTH_LONG).show();
        });
    }
}