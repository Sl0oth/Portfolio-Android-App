package com.example.portfolio;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import androidx.fragment.app.Fragment;

import com.example.portfolio.databinding.FragmentSciFiNameBinding;

public class SciFiNameFragment extends Fragment {
    FragmentSciFiNameBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentSciFiNameBinding.inflate(inflater, container, false);

        binding.generateBTN.setOnClickListener(v -> {
            String firstName = binding.firstET.getText().toString().trim();
            String lastName = binding.lastET.getText().toString().trim();
            String city = binding.cityET.getText().toString().trim();
            String school = binding.schoolET.getText().toString().trim();
            String pet = binding.petET.getText().toString().trim();
            String favorite = binding.foodET.getText().toString().trim();

            if (firstName.isEmpty() || lastName.isEmpty() || city.isEmpty()
                    || school.isEmpty() || pet.isEmpty() || favorite.isEmpty()) {
                binding.sifiName.setText("Please fill in all the fields.");
            } else {
                String firstTwo = firstName.substring(0, Math.min(2, firstName.length()));
                String lastThree = lastName.substring(0, Math.min(3, lastName.length()));
                String cityTwo = city.substring(0, Math.min(2, city.length()));
                String schoolThree = school.substring(0, Math.min(3, school.length()));

                List<String> parts = Arrays.asList(firstTwo, lastThree, cityTwo, schoolThree, pet, favorite);
                Collections.shuffle(parts);

                String sciFiFirst = parts.get(0) + parts.get(1);
                String sciFiLast = parts.get(2) + parts.get(3);
                String sciFiOrigin = parts.get(4) + parts.get(5);

                binding.sifiName.setText(sciFiFirst + " " + sciFiLast
                        + " from the planet " + sciFiOrigin);
            }
        });

        return binding.getRoot();
    }
}
