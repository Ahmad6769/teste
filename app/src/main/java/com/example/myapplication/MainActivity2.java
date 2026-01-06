package com.example.myapplication;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    TextView reviewd, notess;
    ImageView photo;
    Button back;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
            reviewd = findViewById(R.id.textView3);
            notess = findViewById(R.id.textView5);
            photo = findViewById(R.id.imageView2);
            back = findViewById(R.id.button);
        Intent intent = getIntent();

        String notes = intent.getStringExtra("notes");
        String siteType = intent.getStringExtra("siteType");
        Bitmap bitmap = intent.getParcelableExtra("image");

        notess.setText(notes);
        reviewd.setText(siteType);
        photo.setImageBitmap(bitmap);

        back.setOnClickListener(view -> {
            Intent intent1 = new Intent(MainActivity2.this, MainActivity.class);
            startActivity(intent1);
            finish();
        });
    }
}
