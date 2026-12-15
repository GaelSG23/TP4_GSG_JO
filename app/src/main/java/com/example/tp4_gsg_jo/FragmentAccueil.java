package com.example.tp4_gsg_jo;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentAccueil extends Fragment {

    public FragmentAccueil() {}

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        // Inflate the Fragment layout.
        return inflater.inflate(
                R.layout.activity_accueil,
                container,
                false
        );
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        // Set the Toolbar title.
        requireActivity().setTitle("Accueil");

        // Find the buttons inside the Fragment's View.
        Button btnConnexion = view.findViewById(
                R.id.btnConnexion
        );

        Button btnInscription = view.findViewById(
                R.id.btnInscription
        );

        // Navigate to the login Activity.
        btnConnexion.setOnClickListener(v -> {

            Intent intentConnexion = new Intent(
                    requireContext(),
                    Connexion.class
            );

            startActivity(intentConnexion);
        });

        // Navigate to the registration Activity.
        btnInscription.setOnClickListener(v -> {

            Intent intentInscription = new Intent(
                    requireContext(),
                    NewAccount.class
            );

            startActivity(intentInscription);
        });
    }
}
