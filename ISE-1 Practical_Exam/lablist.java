package com.example.practicalise;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.content.Intent;
import android.view.View;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
public class lablist extends AppCompatActivity {
 Button b1;
 ImageButton img1,img2,img3,img4,img5,img6,img7,img8,img9,img10,img11,img12;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lablist);
        b1 = findViewById(R.id.button3);
        img1=findViewById(R.id.imageButton11);
        img2=findViewById(R.id.imageButton15);
        img3=findViewById(R.id.imageButton13);
        img4=findViewById(R.id.imageButton14);
        img5=findViewById(R.id.imageButton16);
        img6=findViewById(R.id.imageButton17);
        img7=findViewById(R.id.imageButton18);
        img8=findViewById(R.id.imageButton19);
        img9=findViewById(R.id.imageButton20);
        img10=findViewById(R.id.imageButton21);
        img11=findViewById(R.id.imageButton22);
        img12=findViewById(R.id.imageButton23);

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(lablist.this, MainActivity.class);
                startActivity(intent);

            }
        });
        img1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(lablist.this, lab1.class);
                startActivity(intent);

            }
        });
        img2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(lablist.this, lab2.class);
                startActivity(intent);

            }
        });
        img3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(lablist.this, lab3.class);
                startActivity(intent);

            }
        });
        img4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(lablist.this, lab4.class);
                startActivity(intent);

            }
        });
        img5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(lablist.this, lab5.class);
                startActivity(intent);

            }
        });
        img6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(lablist.this, lab6.class);
                startActivity(intent);

            }
        });
        img7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(lablist.this, lab7.class);
                startActivity(intent);

            }
        });
        img8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(lablist.this, lab8.class);
                startActivity(intent);

            }
        });
        img9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(lablist.this, lab9.class);
                startActivity(intent);

            }
        });
        img10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(lablist.this, lab10.class);
                startActivity(intent);

            }
        });
        img11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(lablist.this, lab11.class);
                startActivity(intent);

            }
        });
        img12.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(lablist.this, lab12.class);
                startActivity(intent);

            }
        });
    }
}