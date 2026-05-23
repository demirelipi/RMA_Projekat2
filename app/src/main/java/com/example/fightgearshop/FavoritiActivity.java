package com.example.fightgearshop;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;
import java.util.ArrayList;

public class FavoritiActivity extends AppCompatActivity {
    private ListView lvFavoriti;
    private ArrayList<Proizvod> lista;
    private ProizvodAdapter adapter;
    private DatabaseReference mRef;


    private Button btnDodajNovo, btnProfil, btnOdjava;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shop); // Koristimo isti layout

        lvFavoriti = findViewById(R.id.lvProducts);

        // POVEZIVANJE GUMBIMA IZ XML-a
        btnDodajNovo = findViewById(R.id.btnDodajNovo);
        btnProfil = findViewById(R.id.btnProfil);
        btnOdjava = findViewById(R.id.btnOdjava);

        lista = new ArrayList<>();

        String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();

        mRef = FirebaseDatabase.getInstance("https://fightgearshop-46164-default-rtdb.europe-west1.firebasedatabase.app/")
                .getReference("Favoriti")
                .child(userId);

        adapter = new ProizvodAdapter(this, lista);
        lvFavoriti.setAdapter(adapter);

        mRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                lista.clear();
                for (DataSnapshot data : snapshot.getChildren()) {
                    lista.add(data.getValue(Proizvod.class));
                }
                adapter.notifyDataSetChanged();
            }
            @Override
            public void onCancelled(DatabaseError error) {}
        });


        btnDodajNovo.setOnClickListener(v -> {
            startActivity(new Intent(this, DodajOglasActivity.class));
        });


        btnProfil.setOnClickListener(v -> {
            startActivity(new Intent(this, ProfilActivity.class));
        });


        btnOdjava.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK); // Čisti historiju prozora
            startActivity(intent);
            finish();
        });
    }
}