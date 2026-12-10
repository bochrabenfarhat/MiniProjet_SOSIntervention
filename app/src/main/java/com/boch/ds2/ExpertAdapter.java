package com.boch.ds2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.ArrayList;

// adaptateur bech yaffichi les experts fil ListView
public class ExpertAdapter extends ArrayAdapter<Expert> /*adaptateur mta3 liste experts*/{

    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        super(context, 0, experts);
    }

    @NonNull
    @Override
    public View getView/*Android y3ayetlha kol mara bech yaffichi ligne jdida fil ListVie */(int position, View convertView, ViewGroup parent) {

        // ken fama ligne mawjouda nesta3mlouha sinon nsan3ou wa7da jdida
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        // njibou l expert elli fi position hedhi
        Expert expert = getItem(position);

        ImageView image = convertView.findViewById(R.id.img_expert_bbf);
        TextView nom = convertView.findViewById(R.id.tv_nom_bbf);
        TextView specialite = convertView.findViewById(R.id.tv_specialite_bbf);
        TextView tarif = convertView.findViewById(R.id.tv_tarif_bbf);
        View dispo = convertView.findViewById(R.id.view_disponible_bbf);

        // n3abbiw données fil item
        nom.setText(expert.getNom());/*naffichiw esm l expert*/
        specialite.setText(expert.getSpecialite());/*naffichiw spécialité*/
        tarif.setText(expert.getTarifHoraire() + " DT/h");/*naffichiw tarif horaire*/

        image.setImageResource(expert.getIconeResId());
        // nbadlou loun carré disponibilité 7asb état mta3 l expert
        if(expert.isEstDisponible())  // expert disponible carré vert
        {dispo.setBackgroundColor(android.graphics.Color.GREEN);}
        else {dispo.setBackgroundColor(android.graphics.Color.RED);} // expert non disponible carré rouge
        // narja3ou ligne l ListView ba3d ma 3abbineha données
        return convertView;
    }
}