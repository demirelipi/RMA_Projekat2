package com.example.fightgearshop;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;

public class ProizvodAdapter extends ArrayAdapter<Proizvod> {

    private final String BAZA_URL = "https://fightgearshop-46164-default-rtdb.europe-west1.firebasedatabase.app/";

    public ProizvodAdapter(Context context, ArrayList<Proizvod> lista) {
        super(context, 0, lista);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Proizvod p = getItem(position);
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_proizvod, parent, false);
        }

        ImageView ivProizvod = convertView.findViewById(R.id.ivProizvod);
        TextView tvNaziv = convertView.findViewById(R.id.tvNaziv);
        TextView tvCijena = convertView.findViewById(R.id.tvCijena);

        Button btnObrisi = convertView.findViewById(R.id.btnObrisi);
        Button btnKupi = convertView.findViewById(R.id.btnKupi);
        Button btnFavoriti = convertView.findViewById(R.id.btnFavoriti);

        if (p != null) {
            tvNaziv.setText(p.naziv);
            tvCijena.setText(p.cijena + " KM");

            if (p.slikaUrl != null && !p.slikaUrl.isEmpty()) {
                Picasso.get().load(p.slikaUrl).into(ivProizvod);
            } else {
                ivProizvod.setImageResource(android.R.drawable.ic_menu_gallery);
            }

            String trenutniKorisnikId = FirebaseAuth.getInstance().getCurrentUser().getUid();
            String vlasnikOglasaId = p.autorId;

            if (vlasnikOglasaId != null && vlasnikOglasaId.equals(trenutniKorisnikId)) {
                btnObrisi.setVisibility(View.VISIBLE);
                btnKupi.setVisibility(View.GONE);
                btnFavoriti.setVisibility(View.GONE);
            } else {
                btnObrisi.setVisibility(View.GONE);
                btnKupi.setVisibility(View.VISIBLE);

                if (getContext() instanceof FavoritiActivity) {
                    btnFavoriti.setVisibility(View.GONE);
                } else {
                    btnFavoriti.setVisibility(View.VISIBLE);

                    FirebaseDatabase.getInstance(BAZA_URL).getReference("Favoriti")
                            .child(trenutniKorisnikId).child(p.id).get().addOnCompleteListener(task -> {
                                if (task.isSuccessful() && task.getResult().exists()) {
                                    btnFavoriti.setCompoundDrawablesWithIntrinsicBounds(android.R.drawable.btn_star_big_on, 0, 0, 0);
                                    btnFavoriti.setBackgroundTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.RED));
                                    btnFavoriti.setTag("ON");
                                } else {
                                    btnFavoriti.setCompoundDrawablesWithIntrinsicBounds(android.R.drawable.btn_star_big_off, 0, 0, 0);
                                    btnFavoriti.setBackgroundTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.GRAY));
                                    btnFavoriti.setTag("OFF");
                                }
                            });
                }
            }

            btnKupi.setOnClickListener(v -> {
                FirebaseDatabase.getInstance(BAZA_URL).getReference("Oglasi").child(p.id).removeValue();
                FirebaseDatabase.getInstance(BAZA_URL).getReference("Favoriti").child(trenutniKorisnikId).child(p.id).removeValue()
                        .addOnSuccessListener(aVoid -> {
                            Toast.makeText(getContext(), "Uspješno ste kupili: " + p.naziv, Toast.LENGTH_LONG).show();
                        });
            });

            btnObrisi.setOnClickListener(v -> {
                FirebaseDatabase.getInstance(BAZA_URL).getReference("Oglasi").child(p.id).removeValue()
                        .addOnSuccessListener(aVoid -> {
                            Toast.makeText(getContext(), "Oglas uspješno obrisan!", Toast.LENGTH_SHORT).show();
                        });
            });

            btnFavoriti.setOnClickListener(v -> {
                String stanje = btnFavoriti.getTag() != null ? btnFavoriti.getTag().toString() : "OFF";

                if (stanje.equals("ON")) {
                    FirebaseDatabase.getInstance(BAZA_URL).getReference("Favoriti")
                            .child(trenutniKorisnikId).child(p.id).removeValue()
                            .addOnSuccessListener(aVoid -> {
                                btnFavoriti.setCompoundDrawablesWithIntrinsicBounds(android.R.drawable.btn_star_big_off, 0, 0, 0);
                                btnFavoriti.setBackgroundTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.GRAY));
                                btnFavoriti.setTag("OFF");
                                Toast.makeText(getContext(), "Uklonjeno iz favorita!", Toast.LENGTH_SHORT).show();
                            });
                } else {
                    FirebaseDatabase.getInstance(BAZA_URL).getReference("Favoriti")
                            .child(trenutniKorisnikId).child(p.id).setValue(p)
                            .addOnSuccessListener(aVoid -> {
                                btnFavoriti.setCompoundDrawablesWithIntrinsicBounds(android.R.drawable.btn_star_big_on, 0, 0, 0);
                                btnFavoriti.setBackgroundTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.RED));
                                btnFavoriti.setTag("ON");
                                Toast.makeText(getContext(), "Dodano u favorite!", Toast.LENGTH_SHORT).show();
                            });
                }
            });
        }

        return convertView;
    }
}