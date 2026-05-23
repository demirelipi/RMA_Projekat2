package com.example.fightgearshop;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SearchView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;
import java.util.ArrayList;

public class ShopActivity extends AppCompatActivity {
    private ListView lvProducts;
    private ArrayList<Proizvod> lista, svaLista;
    private ProizvodAdapter adapter;
    private DatabaseReference mRef;
    private Button btnDodajNovo, btnFavoriti, btnProfil, btnOdjava;
    private SearchView searchView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shop);

        lvProducts = findViewById(R.id.lvProducts);
        searchView = findViewById(R.id.searchView);
        btnDodajNovo = findViewById(R.id.btnDodajNovo);
        btnFavoriti = findViewById(R.id.btnFavoriti);
        btnProfil = findViewById(R.id.btnProfil);
        btnOdjava = findViewById(R.id.btnOdjava);

        lista = new ArrayList<>();
        svaLista = new ArrayList<>();


        mRef = FirebaseDatabase.getInstance("https://fightgearshop-46164-default-rtdb.europe-west1.firebasedatabase.app/").getReference("Oglasi");

        adapter = new ProizvodAdapter(this, lista);
        lvProducts.setAdapter(adapter);

        mRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                svaLista.clear();
                for (DataSnapshot data : snapshot.getChildren()) {
                    svaLista.add(data.getValue(Proizvod.class));
                }
                lista.clear();
                lista.addAll(svaLista);
                adapter.notifyDataSetChanged();
            }
            @Override
            public void onCancelled(DatabaseError error) {}
        });


        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { return false; }

            @Override
            public boolean onQueryTextChange(String newText) {
                lista.clear();
                for (Proizvod p : svaLista) {
                    if (p.naziv.toLowerCase().contains(newText.toLowerCase())) {
                        lista.add(p);
                    }
                }
                adapter.notifyDataSetChanged();
                return true;
            }
        });

        btnDodajNovo.setOnClickListener(v -> startActivity(new Intent(this, DodajOglasActivity.class)));
        btnFavoriti.setOnClickListener(v -> startActivity(new Intent(this, FavoritiActivity.class)));
        btnProfil.setOnClickListener(v -> startActivity(new Intent(this, ProfilActivity.class)));
        btnOdjava.setOnClickListener(v -> {
            FirebaseAuth.getInstance().signOut();
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}