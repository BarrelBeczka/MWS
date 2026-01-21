package com.example.mws;

import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// Główna aktywność aplikacji, zarządza nawigacją między ekranami
public class MainActivity extends AppCompatActivity {

    private com.example.mws.databinding.ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Inicjalizacja ViewBinding
        binding = com.example.mws.databinding.ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        EdgeToEdge.enable(this);
        
        // Obsługa wcięć systemowych (pasek stanu itp.)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (widok, wciecia) -> {
            Insets paskiSystemowe = wciecia.getInsets(WindowInsetsCompat.Type.systemBars());
            widok.setPadding(paskiSystemowe.left, paskiSystemowe.top, paskiSystemowe.right, paskiSystemowe.bottom);
            return wciecia;
        });

        // Załaduj domyślny ekran (Lista wydatków) na start
        zaladujFragment(new ListaFragment());

        // Ustaw słuchaczy kliknięć na przyciski nawigacyjne
        binding.przyciskLista.setOnClickListener(v -> zaladujFragment(new ListaFragment()));
        binding.przyciskWykres.setOnClickListener(v -> zaladujFragment(new WykresFragment()));
    }

    // Metoda pomocnicza do podmieniania fragmentów w kontenerze
    private void zaladujFragment(androidx.fragment.app.Fragment fragment) {
        androidx.fragment.app.FragmentManager menedzerFragmentow = getSupportFragmentManager();
        androidx.fragment.app.FragmentTransaction transakcja = menedzerFragmentow.beginTransaction();
        // Podmień zawartość kontenera na nowy fragment
        transakcja.replace(R.id.kontener_fragmentow, fragment);
        transakcja.commit(); // Zatwierdź zmianę
    }
}