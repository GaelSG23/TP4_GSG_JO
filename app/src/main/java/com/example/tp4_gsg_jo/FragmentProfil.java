package com.example.tp4_gsg_jo;

import android.os.Bundle;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.example.tp4_gsg_jo.Database.DatabaseManager;
import com.example.tp4_gsg_jo.Database.Entities.Client;

public class FragmentProfil extends Fragment {

    private DatabaseManager databaseManager;
    private Client client;

    private EditText etNom;
    private EditText etCourriel;
    private EditText etMotDePasse;
    private EditText etAdresse;
    private EditText etTelephone;

    public FragmentProfil() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.activity_profil, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        requireActivity().setTitle(R.string.profile_title);

        etNom = view.findViewById(R.id.etProfilNom);
        etCourriel = view.findViewById(R.id.etProfilCourriel);
        etMotDePasse = view.findViewById(R.id.etProfilMotDePasse);
        etAdresse = view.findViewById(R.id.etProfilAdresse);
        etTelephone = view.findViewById(R.id.etProfilTelephone);

        Button btnModifier = view.findViewById(R.id.btnModifierProfil);
        Button btnDeconnexion = view.findViewById(R.id.btnDeconnexion);

        databaseManager = new DatabaseManager(requireContext());

        client = databaseManager.findClientById(Session.getId(requireContext()));

        if (client == null) {
            Toast.makeText(requireContext(), R.string.login_required, Toast.LENGTH_SHORT).show();
            ((BaseActivity) requireActivity()).navigateTo(R.id.nav_accueil);
            return;
        }

        chargerProfil();

        btnModifier.setOnClickListener(v -> modifierProfil());
        btnDeconnexion.setOnClickListener(v -> confirmerDeconnexion());
    }

    private void chargerProfil() {
        etNom.setText(client.getNom());
        etCourriel.setText(client.getCourriel());
        etMotDePasse.setText(client.getMdp());
        etAdresse.setText(client.getAddress());
        etTelephone.setText(client.getTel());
    }

    private void modifierProfil() {
        String nom = etNom.getText().toString().trim();
        String courriel = etCourriel.getText().toString().trim();
        String motDePasse = etMotDePasse.getText().toString();
        String adresse = etAdresse.getText().toString().trim();
        String telephone = etTelephone.getText().toString().trim();

        // minimum 5 caracteres pour le nom usager.
        if (nom.length() < 5) {
            etNom.setError(getString(R.string.required_name));
            etNom.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(courriel).matches()) {
            etCourriel.setError(getString(R.string.invalid_email));
            etCourriel.requestFocus();
            return;
        }

        if (motDePasse.length() < 6) {
            etMotDePasse.setError(getString(R.string.invalid_password));
            etMotDePasse.requestFocus();
            return;
        }

        if (!courriel.equalsIgnoreCase(client.getCourriel())
                && databaseManager.emailExists(courriel)) {
            etCourriel.setError("Ce courriel est déjà utilisé.");
            etCourriel.requestFocus();
            return;
        }

        client.setNom(nom);
        client.setCourriel(courriel);
        client.setMdp(motDePasse);
        client.setAddress(adresse);
        client.setTel(telephone);

        if (databaseManager.updateClient(client)) {
            Toast.makeText(requireContext(), R.string.profile_saved, Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(requireContext(), R.string.profile_error, Toast.LENGTH_SHORT).show();
        }
    }

    private void confirmerDeconnexion() {
        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.logout)
                .setMessage(R.string.logout_confirmation)
                .setNegativeButton("ANNULER", (dialog, which) -> dialog.dismiss())
                .setPositiveButton("OUI", (dialog, which) -> {
                    Session.deconnecter(requireContext());
                    BaseActivity activity = (BaseActivity) requireActivity();
                    activity.mettreAJourMenu();
                    activity.navigateTo(R.id.nav_accueil);
                })
                .show();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (databaseManager != null) {
            databaseManager.close();
            databaseManager = null;
        }
    }
}