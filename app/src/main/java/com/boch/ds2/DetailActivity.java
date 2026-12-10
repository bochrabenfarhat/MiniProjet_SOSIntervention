package com.boch.ds2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import android.net.Uri;
import android.widget.Button;
import android.widget.Toast;

public class DetailActivity extends AppCompatActivity {
    TextView nom, specialite, tarif, telephone, email, rang;
    ImageView image;
    Button appeler, localiser, devis;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        // norbtou les composants mta3 interface
        nom = findViewById(R.id.tv_nom_bbf);
        specialite = findViewById(R.id.tv_specialite_bbf);
        tarif = findViewById(R.id.tv_tarif_bbf);
        telephone = findViewById(R.id.tv_telephone_bbf);
        email = findViewById(R.id.tv_email_bbf);
        rang = findViewById(R.id.tv_rang_bbf);
        image = findViewById(R.id.img_expert_bbf);
        appeler = findViewById(R.id.btn_appeler_bbf);
        localiser = findViewById(R.id.btn_localiser_bbf);
        devis = findViewById(R.id.btn_devis_bbf);

        Intent i = getIntent();   // narj3ou les données elli jet men MainActivity
        String n = i.getStringExtra("BBF_NOM");
        String s = i.getStringExtra("BBF_SPECIALITE");
        double t = i.getDoubleExtra("BBF_TARIF",0);
        String tel = i.getStringExtra("BBF_TELEPHONE");
        String em = i.getStringExtra("BBF_EMAIL");
        int pos = i.getIntExtra("BBF_POSITION",0);
        // naffichiw données l expert
        nom.setText("Nom : " + n);
        specialite.setText("Specialite : " + s);
        tarif.setText("Tarif : " + t + " DT/h");
        telephone.setText("Telephone : " + tel);
        email.setText("Email : " + em);
        rang.setText("Intervenant n°" + pos + " sur 12"); // naffichiw rang l expert fil liste
        image.setImageResource(R.mipmap.ic_launcher);
        // bouton appeler
        appeler.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { /* nsan3ou Intent bech n7ellou application téléphone*/
                Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + tel));
                if(intent.resolveActivity(getPackageManager()) != null)   // net2akdou elli fama application téléphone
                {startActivity(intent);  } /*  n7ellou application téléphone*/
                else {Toast.makeText(DetailActivity.this, "Impossible d effectuer l appel", Toast.LENGTH_SHORT).show();}
            }
        });
        // bouton localiser
        localiser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { /* narj3ou coordonnées GPS mta3 l expert*/
                double lat = i.getDoubleExtra("BBF_LATITUDE", 0);
                double lng = i.getDoubleExtra("BBF_LONGITUDE", 0);
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("geo:" + lat + "," + lng)); // nsan3ou Intent bech n7ellou Maps
                if(intent.resolveActivity(getPackageManager()) != null) // net2akdou elli fama application GPS
                {startActivity(intent);} // n7ellou Maps
                else {Toast.makeText(DetailActivity.this, "Impossible d ouvrir la localisation", Toast.LENGTH_SHORT).show();}  // message erreur
            }
        });
        // bouton demander un devis
        devis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_SENDTO);   // nsan3ou Intent email
                intent.setData(Uri.parse("mailto:" + em));  // email mta3 l expert
                intent.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis");   // sujet mta3 l email
                intent.putExtra(Intent.EXTRA_TEXT, "Bonjour,\nJe souhaite recevoir un devis pour le service " + s +".\n\nBochra Ben Farhat");  // contenu mta3 l email
                if(intent.resolveActivity(getPackageManager()) != null)  // net2akdou elli fama application email
                {startActivity(intent);}    // n7ellou application email
                else {Toast.makeText(DetailActivity.this, "Impossible d envoyer un devis", Toast.LENGTH_SHORT).show();} // message erreur
            }
        });

    }
}