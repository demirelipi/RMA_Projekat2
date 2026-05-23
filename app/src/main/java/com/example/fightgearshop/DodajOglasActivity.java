package com.example.fightgearshop;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class DodajOglasActivity extends AppCompatActivity {
    private EditText etNaziv, etCijena, etOpis, etSlikaUrl;
    private Button btnDodaj;
    private DatabaseReference mRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dodaj_oglas);

        etNaziv = findViewById(R.id.etNaziv);
        etCijena = findViewById(R.id.etCijena);
        etOpis = findViewById(R.id.etOpis);
        etSlikaUrl = findViewById(R.id.etSlikaUrl);
        btnDodaj = findViewById(R.id.btnDodaj);


        mRef = FirebaseDatabase.getInstance("https://fightgearshop-46164-default-rtdb.europe-west1.firebasedatabase.app/").getReference("Oglasi");

        btnDodaj.setOnClickListener(v -> {
            String naziv = etNaziv.getText().toString().trim();
            String cijena = etCijena.getText().toString().trim();
            String opis = etOpis.getText().toString().trim();
            String slikaUrl = etSlikaUrl.getText().toString().trim();

            if (naziv.isEmpty() || cijena.isEmpty()) {
                Toast.makeText(this, "Popuni naziv i cijenu!", Toast.LENGTH_SHORT).show();
                return;
            }

            String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
            String id = mRef.push().getKey();

            if (id != null) {

                Proizvod p = new Proizvod(id, naziv, cijena, opis, userId, slikaUrl);

                mRef.child(id).setValue(p)
                        .addOnSuccessListener(aVoid -> {
                            Toast.makeText(DodajOglasActivity.this, "Oglas uspješno objavljen!", Toast.LENGTH_SHORT).show();
                            finish(); // Zatvara aktivnost i vraća te na Shop ekran
                        })
                        .addOnFailureListener(e -> {
                            Toast.makeText(DodajOglasActivity.this, "Greška: " + e.getMessage(), Toast.LENGTH_LONG).show();
                        });
            }
        });
    }
}