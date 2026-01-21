package com.example.mws;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.example.mws.databinding.FragmentListaBinding;

import java.util.ArrayList;
import java.util.List;

// Fragment wyświetlający listę wydatków
public class ListaFragment extends Fragment {

    private FragmentListaBinding binding;

    public ListaFragment() {
        // Pusty konstruktor wymagany przez system
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Powiązanie widoku z kodem (ViewBinding)
        binding = FragmentListaBinding.inflate(inflater, container, false);

        // Konfiguracja listy (RecyclerView) - menedżer układu liniowego
        binding.listaWydatkow.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(getContext()));
        
        // Tworzenie sztucznych danych
        List<Wydatek> daneTestowe = new ArrayList<>();
        daneTestowe.add(new Wydatek("Obiad", 25.50, "Jedzenie"));
        daneTestowe.add(new Wydatek("Ksero notatek", 12.00, "Edukacja"));
        daneTestowe.add(new Wydatek("Impreza", 50.00, "Rozrywka"));
        daneTestowe.add(new Wydatek("Bilet autobusowy", 4.00, "Transport"));
        
        // Utworzenie adaptera i przypisanie go do listy
        MojAdapterRecyclerView adapter = new MojAdapterRecyclerView(daneTestowe);
        binding.listaWydatkow.setAdapter(adapter);

        // Obsługa kliknięcia przycisku dodawania - otwiera dialog
        binding.przyciskDodaj.setOnClickListener(v -> pokazDialogDodawania());

        return binding.getRoot();
    }

    // Metoda wyświetlająca okienko dialogowe z formularzem
    private void pokazDialogDodawania() {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(getContext());
        // Wczytanie widoku formularza z pliku XML
        View view = getLayoutInflater().inflate(R.layout.dialog_dodaj_wydatek, null);
        
        // Konfiguracja Spinnera (listy rozwijanej) kategorią z zasobów
        android.widget.Spinner spinner = view.findViewById(R.id.spinner_kategoria);
        android.widget.ArrayAdapter<CharSequence> adapter = android.widget.ArrayAdapter.createFromResource(getContext(),
                R.array.categories_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);

        builder.setView(view);
        android.app.AlertDialog dialog = builder.create();

        // Obsługa przycisku "Zapisz" w dialogu
        view.findViewById(R.id.przycisk_zapisz).setOnClickListener(saveView -> {
            android.widget.EditText etOpis = view.findViewById(R.id.pole_opis);
            String opis = etOpis.getText().toString();
            // Wyświetlenie komunikatu (Toast) potwierdzającego
            android.widget.Toast.makeText(getContext(), "Dodano: " + opis, android.widget.Toast.LENGTH_SHORT).show();
            dialog.dismiss(); // Zamknięcie dialogu
        });

        dialog.show();
    }
    
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null; // Czyszczenie bindingu dla uniknięcia wycieków pamięci
    }
}
