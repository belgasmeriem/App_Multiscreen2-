package com.example.app_multiscreen2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Main2 extends AppCompatActivity {

    Button b2;
    TextView t4,t5,t6;
    ImageView imageView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.main2);

        b2 = findViewById(R.id.b2);
        t4 = findViewById(R.id.t4);
        t5 = findViewById(R.id.t5);
        t6 = findViewById(R.id.t6);
        imageView=findViewById(R.id.imageView2);


        // Récupération des données envoyées par Main1
        Intent intent = getIntent();
        String s1 = intent.getStringExtra("c1");
        String s2 = intent.getStringExtra("c2");
        String s3 = intent.getStringExtra("c3");
        t4.setText(s1);
        t5.setText(s2);
        t6.setText(s3);

        // 🔘 Bouton pour revenir à Main1
        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent relation = new Intent(Main2.this, Main1.class);
                startActivity(relation);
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
}
