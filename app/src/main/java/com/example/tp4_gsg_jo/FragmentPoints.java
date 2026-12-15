package com.example.tp4_gsg_jo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.tp4_gsg_jo.Database.DatabaseManager;
import com.example.tp4_gsg_jo.Database.Entities.Client;

public class FragmentPoints extends Fragment {

    private DatabaseManager databaseManager;

    public FragmentPoints() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.activity_points, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        requireActivity().setTitle(R.string.points_title);

        TextView tvPoints = view.findViewById(R.id.tvPoints);
        TextView tvEquivalent = view.findViewById(R.id.tvEquivalentPoints);

        databaseManager = new DatabaseManager(requireContext());
        databaseManager.getWritableDatabase();

        Client client = databaseManager.findClientById(Session.getId(requireContext()));
        if (client == null) {
            Toast.makeText(requireContext(), R.string.login_required, Toast.LENGTH_SHORT).show();
            ((BaseActivity) requireActivity()).navigateTo(R.id.nav_accueil);
            return;
        }

        // mis a jour des points
        float points = client.getPoints();
        float equivalent = (points / 100f) * 0.75f;

        tvPoints.setText(getString(R.string.points_value, points));
        tvEquivalent.setText(getString(R.string.points_equivalent, equivalent));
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

