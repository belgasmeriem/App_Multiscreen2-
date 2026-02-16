package com.example.app_multiscreen2;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class activity11 extends AppCompatActivity {

    ImageButton img1, img2;
    ImageView imageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_11);

        img1=findViewById(R.id.imageButton);
        img2=findViewById(R.id.imageButton2);
        imageView=findViewById(R.id.imageView2);


        img1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                MediaPlayer media= MediaPlayer.create(getApplicationContext(), R.raw.chat);
                media.start();

                Toast.makeText(getApplicationContext(),
                        "Coucou Chat", Toast.LENGTH_SHORT).show();
            }
        });

        img2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                MediaPlayer media = MediaPlayer.create(getApplicationContext(), R.raw.chien);
                media.start();

                Toast.makeText(getApplicationContext(),
                        "Coucou Chien", Toast.LENGTH_SHORT).show();
            }
        });

        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i=new Intent(getApplicationContext(), MainActivity.class);
                startActivity(i);
            }
        });




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void afficher1(View view){
        Toast t= Toast.makeText (getApplicationContext(), "Coucou Chat", Toast.LENGTH_SHORT);
        t.show();
    }

    public void afficher2(View view){
        Toast t= Toast.makeText (getApplicationContext(), "Coucou Chien", Toast.LENGTH_SHORT);
        t.show();
    }
}