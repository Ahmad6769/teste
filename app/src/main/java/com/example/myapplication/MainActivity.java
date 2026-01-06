package com.example.myapplication;

import android.graphics.drawable.BitmapDrawable;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    TextView appname, SiteType, VisitNotes;
    Spinner spinner;
    EditText Notes;
    Button pic, detail;
    ImageView img;

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 0 && resultCode == RESULT_OK && data != null) {
            Bitmap photo = (Bitmap) data.getExtras().get("data");
            img.setImageBitmap(photo);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        appname = findViewById(R.id.appname);
        SiteType = findViewById(R.id.SiteType);
        VisitNotes = findViewById(R.id.VisitNotes);
        spinner = findViewById(R.id.spinner);
        Notes = findViewById(R.id.Notes);
        pic = findViewById(R.id.pic);
        detail = findViewById(R.id.detail);
        img = findViewById(R.id.imageView);

        String[] items = new String[]{ "Home", "Office", "retailStore", "bar"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                items);
        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        detail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (Notes.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please Enter Notes", Toast.LENGTH_SHORT).show();
                }
                else {
                    if (img.getDrawable() == null) {
                        Toast.makeText(MainActivity.this, "Please Take Photo", Toast.LENGTH_SHORT).show();
                    }
                    else {
                        Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                        intent.putExtra("notes", Notes.getText().toString());
                        intent.putExtra("siteType", spinner.getSelectedItem().toString());
                        Bitmap bitmap = ((BitmapDrawable) img.getDrawable()).getBitmap();
                        intent.putExtra("image", bitmap);
                        startActivity(intent);
                    }
                }
            }
        });

        pic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(intent, 0);
            }
        });
    }
}
