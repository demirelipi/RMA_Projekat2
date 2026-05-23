package com.example.fightgearshop;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class ProfilActivity extends AppCompatActivity {
    private TextView tvEmail;
    private EditText etSifra;
    private Button btnNazad;
    private FirebaseUser user;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil);

        tvEmail = findViewById(R.id.tvEmail);
        etSifra = findViewById(R.id.etSifra);
        btnNazad = findViewById(R.id.btnNazad);

        user = FirebaseAuth.getInstance().getCurrentUser();

        if (user != null) {
            tvEmail.setText(user.getEmail());
        }

        btnNazad.setOnClickListener(v -> {
            String novaSifra = etSifra.getText().toString().trim();

            if (novaSifra.isEmpty()) {
                finish();
            } else {
                if (user != null) {
                    user.updatePassword(novaSifra).addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Toast.makeText(this, "Lozinka uspješno ažurirana!", Toast.LENGTH_SHORT).show();
                            finish();
                        } else {
                            Toast.makeText(this, "Greška: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                        }
                    });
                }
            }
        });
    }
}