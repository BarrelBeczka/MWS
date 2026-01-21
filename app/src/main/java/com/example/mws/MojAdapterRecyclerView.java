package com.example.mws;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

// Adapter łączący dane (listę wydatków) z widokiem (RecyclerView)
public class MojAdapterRecyclerView extends RecyclerView.Adapter<MojAdapterRecyclerView.ViewHolder> {

    private List<Wydatek> dane;

    public MojAdapterRecyclerView(List<Wydatek> dane) {
        this.dane = dane;
    }

    // Tworzy nowy widok dla pojedynczego elementu listy (wiersza)
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup rodzic, int typWidoku) {
        View widok = LayoutInflater.from(rodzic.getContext()).inflate(R.layout.wiersz_wydatek, rodzic, false);
        return new ViewHolder(widok);
    }

    // Wypełnia widok danymi z odpowiedniej pozycji na liście
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int pozycja) {
        Wydatek wydatek = dane.get(pozycja);
        holder.tekstOpis.setText(wydatek.pobierzOpis());
        holder.tekstKategoria.setText(wydatek.pobierzKategorie());
        holder.tekstKwota.setText(String.format("%.2f PLN", wydatek.pobierzKwote()));
    }

    // Zwraca liczbę wszystkich elementów na liście
    @Override
    public int getItemCount() {
        return dane.size();
    }

    // Klasa wewnętrzna trzymająca referencje do elementów UI w wierszu
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tekstOpis, tekstKategoria, tekstKwota;

        ViewHolder(View itemView) {
            super(itemView);
            tekstOpis = itemView.findViewById(R.id.tekst_opis);
            tekstKategoria = itemView.findViewById(R.id.tekst_kategoria);
            tekstKwota = itemView.findViewById(R.id.tekst_kwota);
        }
    }
}
