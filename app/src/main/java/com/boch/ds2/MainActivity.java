package com.boch.ds2;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // liste mta3 les experts
    ArrayList<Expert> experts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // nsan3ou liste fergha bech n7ottou feha les experts
        experts = new ArrayList<>();

        // n3abbiw liste b 12 experts
        // experts.add nzid expert fil liste ou new Expert nsan3 objet Expert jdid
        experts.add(new Expert(
                "Ali Ben Salem",
                "Plombier",
                40,
                "20111222",
                "ali@gmail.com",
                36.80,
                10.18,
                true,
                R.mipmap.ic_launcher
        ));

        experts.add(new Expert(
                "Sami Trabelsi",
                "Serrurier",
                60,
                "22123456",
                "sami@gmail.com",
                36.81,
                10.20,
                false,
                R.mipmap.ic_launcher
        ));

        experts.add(new Expert(
                "Mouna Ben Ali",
                "Electricien",
                55,
                "22334455",
                "mouna@gmail.com",
                36.85,
                10.14,
                true,
                R.mipmap.ic_launcher
        ));

        experts.add(new Expert(
                "Ahmed Jlassi",
                "Telecom",
                45,
                "55443322",
                "ahmed@gmail.com",
                36.75,
                10.15,
                false,
                R.mipmap.ic_launcher
        ));

        experts.add(new Expert(
                "Nour Gharbi",
                "Plombier",
                35,
                "99887766",
                "nour@gmail.com",
                36.79,
                10.13,
                true,
                R.mipmap.ic_launcher
        ));

        experts.add(new Expert(
                "Yassine Slim",
                "Climatisation",
                70,
                "55446688",
                "yassine@gmail.com",
                36.77,
                10.11,
                false,
                R.mipmap.ic_launcher
        ));

        experts.add(new Expert(
                "Hiba Kefi",
                "Machine a cafe",
                50,
                "22114455",
                "hiba@gmail.com",
                36.74,
                10.12,
                true,
                R.mipmap.ic_launcher
        ));

        experts.add(new Expert(
                "Rim Mzali",
                "Electricien",
                65,
                "99881122",
                "rim@gmail.com",
                36.70,
                10.16,
                false,
                R.mipmap.ic_launcher
        ));

        experts.add(new Expert(
                "Walid Ben Amor",
                "Serrurier",
                45,
                "20101010",
                "walid@gmail.com",
                36.82,
                10.22,
                true,
                R.mipmap.ic_launcher
        ));

        experts.add(new Expert(
                "Khaled Ayari",
                "Telecom",
                35,
                "55112233",
                "khaled@gmail.com",
                36.83,
                10.17,
                true,
                R.mipmap.ic_launcher
        ));

        experts.add(new Expert(
                "Amira Jebali",
                "Climatisation",
                75,
                "77441122",
                "amira@gmail.com",
                36.69,
                10.21,
                false,
                R.mipmap.ic_launcher
        ));

        experts.add(new Expert(
                "Sarra Chaabane",
                "Machine a cafe",
                40,
                "22558899",
                "sarra@gmail.com",
                36.71,
                10.19,
                true,
                R.mipmap.ic_launcher
        ));
    }
}
