package com.example.app_multiscreen2;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class activity8 extends AppCompatActivity {

    Button button3, button4,button5, button6, button7;
    ImageView imageView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_8);

        button3=findViewById(R.id.button3);
        button4=findViewById(R.id.button4);
        button5=findViewById(R.id.button5);
        button6=findViewById(R.id.button6);
        button7=findViewById(R.id.button7);
        imageView=findViewById(R.id.imageView3);

        button5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                afficherAlerte1(v);
            }
        });

        button6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                afficherAlerte2(v);
            }
        });

        button7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                afficherAlerte3(v);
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

    public void afficher3(View view){
        Toast t= Toast.makeText (getApplicationContext(), "Short Toast ", Toast.LENGTH_SHORT);
        t.show();
    }

    public void afficher4(View view){
        Toast t= Toast.makeText (getApplicationContext(), "Long Toast ", Toast.LENGTH_LONG);
        t.show();
    }

    public void afficherAlerte1(View view) {
        AlertDialog.Builder boite;
        boite = new AlertDialog.Builder(activity8.this);
        boite.setTitle("boite de dialogue");
        boite.setIcon(R.drawable.icons1);
        boite.setMessage("This is an alert dialog");
        boite.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which){
                dialog.dismiss();
            }
        });
        boite.show();
    }

    public void afficherAlerte2(View view) {
        AlertDialog.Builder boite;
        boite = new AlertDialog.Builder(activity8.this);
        boite.setTitle("boite de dialogue");
        boite.setIcon(R.drawable.icons1);
        boite.setMessage("Are yous sure to delete");
        boite.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which){
                Toast.makeText(activity8.this, "successfully deleted", Toast.LENGTH_SHORT).show();
            }
        });

        boite.setNegativeButton("No", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
            }
        });

        boite.setCancelable(false);
        boite.show();
    }

    public void afficherAlerte3(View view) {
        // Créer un EditText pour la zone de saisie
        final EditText input = new EditText(activity8.this);
        input.setHint("Entrez votre texte ici");
        input.setPadding(50, 40, 50, 40);

        // Créer la boîte de dialogue
        AlertDialog.Builder boite = new AlertDialog.Builder(activity8.this);
        boite.setTitle("Boîte de dialogue avec saisie");
        boite.setIcon(R.drawable.icons1);
        boite.setMessage("Veuillez entrer votre information :");
        boite.setView(input); // Ajouter la zone de saisie
        boite.setCancelable(false);

        // Bouton Positif (OK/Valider)
        boite.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                String texte = input.getText().toString();
                if (!texte.isEmpty()) {
                    Toast.makeText(activity8.this, "Vous avez saisi : " + texte, Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(activity8.this, "Aucun texte saisi", Toast.LENGTH_SHORT).show();
                }
                dialog.dismiss();
            }
        });

        // Bouton Négatif (Annuler)
        boite.setNegativeButton("Annuler", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(activity8.this, "Annulé", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            }
        });

        // Bouton Neutre (Effacer)
        boite.setNeutralButton("Effacer", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                input.setText(""); // Vide la zone de saisie
                Toast.makeText(activity8.this, "Texte effacé", Toast.LENGTH_SHORT).show();
            }
        });

        // Créer et afficher
        final AlertDialog dialog = boite.create();
        dialog.show();

        // Empêcher le bouton "Effacer" de fermer la boîte
        Button btnNeutre = dialog.getButton(AlertDialog.BUTTON_NEUTRAL);
        btnNeutre.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                input.setText(""); // Vide le texte
                Toast.makeText(activity8.this, "Texte effacé", Toast.LENGTH_SHORT).show();
                // Pas de dismiss() - la boîte reste ouverte
            }
        });
    }
}
