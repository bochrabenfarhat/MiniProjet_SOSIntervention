package com.boch.ds2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import android.widget.ListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.content.Intent;
import android.widget.AdapterView;
import android.view.View;

public class MainActivity extends AppCompatActivity {
    ArrayList<Expert> experts;  // liste mta3 les experts
    ListView lvExperts;  // listview mta3 les experts
    ExpertAdapter adapter; // adaptateur mta3 liste experts
    CheckBox cbDisponible;   // checkbox mta3 disponibilité
    ArrayList<Expert> expertsFiltres; // liste mta3 experts ba3d filtrage
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        experts = new ArrayList<>();  // nsan3ou liste fergha bech n7ottou feha les experts
        expertsFiltres = new ArrayList<>(); // nsan3ou liste filtrée fergha
        // n3abbiw liste b 12 experts
        // experts.add nzid expert fil liste ou new Expert nsan3 objet Expert jdid
        experts.add(new Expert("Ali Ben Salem", "Plombier", 40, "20111222", "ali@gmail.com", 36.80, 10.18, true, R.mipmap.ic_launcher));
        experts.add(new Expert("Sami Trabelsi", "Serrurier", 60, "22123456", "sami@gmail.com", 36.81, 10.20, false, R.mipmap.ic_launcher));
        experts.add(new Expert("Mouna Ben Ali", "Electricien", 55, "22334455", "mouna@gmail.com", 36.85, 10.14, true, R.mipmap.ic_launcher));
        experts.add(new Expert("Ahmed Jlassi", "Telecom", 45, "55443322", "ahmed@gmail.com", 36.75, 10.15, false, R.mipmap.ic_launcher));
        experts.add(new Expert("Nour Gharbi", "Plombier", 35, "99887766", "nour@gmail.com", 36.79, 10.13, true, R.mipmap.ic_launcher));
        experts.add(new Expert("Yassine Slim", "Climatisation", 70, "55446688", "yassine@gmail.com", 36.77, 10.11, false, R.mipmap.ic_launcher));
        experts.add(new Expert("Hiba Kefi", "Machine a cafe", 50, "22114455", "hiba@gmail.com", 36.74, 10.12, true, R.mipmap.ic_launcher));
        experts.add(new Expert("Rim Mzali", "Electricien", 65, "99881122", "rim@gmail.com", 36.70, 10.16, false, R.mipmap.ic_launcher));
        experts.add(new Expert("Walid Ben Amor", "Serrurier", 45, "20101010", "walid@gmail.com", 36.82, 10.22, true, R.mipmap.ic_launcher));
        experts.add(new Expert("Khaled Ayari", "Telecom", 35, "55112233", "khaled@gmail.com", 36.83, 10.17, true, R.mipmap.ic_launcher));
        experts.add(new Expert("Amira Jebali", "Climatisation", 75, "77441122", "amira@gmail.com", 36.69, 10.21, false, R.mipmap.ic_launcher));
        experts.add(new Expert("Sarra Chaabane", "Machine a cafe", 40, "22558899", "sarra@gmail.com", 36.71, 10.19, true, R.mipmap.ic_launcher));

        // norbtou listview w checkbox b interface XML
        lvExperts = findViewById(R.id.lv_experts_bbf);
        cbDisponible = findViewById(R.id.cb_disponible_bbf);
        expertsFiltres.addAll(experts); // n3abbiw liste filtrée b liste originale
        adapter = new ExpertAdapter(this, expertsFiltres); // nsan3ou adaptateur
        lvExperts.setAdapter(adapter); // naffichiw experts fil listview
        cbDisponible.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { /* ki l utilisateur ya3mel check wala ynahi check*/
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) /* Android y3ayet lel onCheckedChanged kol mara el checkbox tetbadel*/ {
                expertsFiltres.clear();   // nfarghou liste filtre 9bal ma n3awdou n3abbiwha
                if(isChecked) { /*  ken checkbox ma3moula check*/
                    for(Expert e : experts) {  /* ndourou 3la liste originale mta3 les experts*/
                        if(e.isEstDisponible()) // ken l expert disponible
                        { expertsFiltres.add(e);   /*nzidouh fil liste filtrée */  }
                    }}
                else { expertsFiltres.addAll(experts);} /*ken ma fama ch check n'affichiw les experts lkol*/
                adapter.notifyDataSetChanged();} // nrafrichiw listview bech tabda taffichi les données jdod
        });
        lvExperts.setOnItemClickListener(new AdapterView.OnItemClickListener(){ /* ki l utilisateur yenzel 3la ligne fil ListView*/
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Expert expert = expertsFiltres.get(position);  // njibou l expert elli dghat 3lih l utilisateur
                Intent i = new Intent(MainActivity.this, DetailActivity.class); /*nasan3ou Intent bech nemchiw men MainActivity lel DetailActivity*/
                // nab3thou ma3loumet l expert
                i.putExtra("BBF_NOM", expert.getNom()); //nab3thou esm l expert
                i.putExtra("BBF_SPECIALITE", expert.getSpecialite()); // nab3thou spécialité
                i.putExtra("BBF_TARIF", expert.getTarifHoraire()); //nab3thou tarif horaire
                i.putExtra("BBF_TELEPHONE", expert.getTelephone()); //nab3thou numéro téléphone
                i.putExtra("BBF_EMAIL", expert.getEmail()); //nab3thou email
                /*nab3thou coordonnées GPS  Bech nesta3mlouhom fel bouton Localiser*/
                i.putExtra("BBF_LATITUDE", expert.getLatitude());
                i.putExtra("BBF_LONGITUDE", expert.getLongitude());
                i.putExtra("BBF_DISPONIBLE", expert.isEstDisponible()); // nab3thou disponibilité
                i.putExtra("BBF_POSITION", position + 1);    // rang mta3 l expert fil liste
                startActivity(i); // n7ellou DetailActivity
            }
        });


    }
}
