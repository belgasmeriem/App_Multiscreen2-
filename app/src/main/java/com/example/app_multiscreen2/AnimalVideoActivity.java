package com.example.app_multiscreen2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AnimalVideoActivity extends AppCompatActivity {

    VideoView videoView;
    ImageView imageView;
    TextView txt;
    MediaController mediaController;
    int currentAnimalIndex;

    String[] animalDescriptions = {
            "L'éléphant est le plus grand animal terrestre. Il utilise sa trompe pour manger et boire.",
            "Le lion est le roi de la savane. Il vit en groupe appelé 'troupe' et chasse en famille.",
            "Le tigre est le plus grand félin du monde. C'est un excellent nageur et chasseur solitaire.",
            "L'ours est un animal puissant qui aime le miel. Il hiberne pendant l'hiver.",
            "La girafe est l'animal le plus grand du monde. Son long cou lui permet de manger les feuilles des arbres.",
            "Le zèbre a des rayures uniques comme des empreintes digitales. Il vit en troupeau en Afrique.",
            "Le panda géant mange du bambou toute la journée. C'est un animal rare et protégé.",
            "Le kangourou saute avec ses puissantes pattes arrière. Il porte son bébé dans sa poche.",
            "Le singe est très intelligent et agile. Il vit dans les arbres et mange des fruits.",
            "Le hibou est un oiseau de nuit avec une excellente vision. Il chasse les petits animaux.",
            "Le pingouin ne peut pas voler mais nage très bien. Il vit dans les régions froides.",
            "L'aigle est un puissant oiseau de proie. Il peut voir sa proie à plusieurs kilomètres."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_animal_video);

        videoView = findViewById(R.id.videoView);
        imageView = findViewById(R.id.imageView5);
        txt = findViewById(R.id.textView2);

        currentAnimalIndex = getIntent().getIntExtra("animalIndex", 1);

        mediaController = new MediaController(this) {
            @Override
            public void hide() {
            }
        };

        mediaController.setPrevNextListeners(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (currentAnimalIndex < 12) {
                            goToAnimal(currentAnimalIndex + 1);
                        }
                    }
                },
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (currentAnimalIndex > 1) {
                            goToAnimal(currentAnimalIndex - 1);
                        }
                    }
                }
        );

        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);

        loadVideo(currentAnimalIndex);

        videoView.setOnPreparedListener(mp -> {
            mediaController.show(0);
        });

        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(getApplicationContext(), activity12.class);
                startActivity(i);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void loadVideo(int animalIndex) {
        int videoResId = getResources().getIdentifier("v" + animalIndex, "raw", getPackageName());
        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + videoResId);
        videoView.setVideoURI(videoUri);
        videoView.start();
        txt.setText(animalDescriptions[animalIndex - 1]);
    }

    private void goToAnimal(int newAnimalIndex) {
        currentAnimalIndex = newAnimalIndex;
        videoView.stopPlayback();
        loadVideo(currentAnimalIndex);
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (videoView != null && videoView.isPlaying()) {
            videoView.pause();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (videoView != null) {
            videoView.stopPlayback();
        }
    }
}