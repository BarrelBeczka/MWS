package com.example.mws;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.example.mws.databinding.FragmentWykresBinding;

// Fragment wyświetlający statystyki (wykres)
public class WykresFragment extends Fragment {

    private FragmentWykresBinding binding;

    public WykresFragment() {
        // Pusty konstruktor wymagany przez system
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Powiązanie widoku (XML) z kodem Javy
        binding = FragmentWykresBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
