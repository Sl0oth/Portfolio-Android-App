package com.example.portfolio;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.example.portfolio.databinding.FragmentMadLibsBinding;

public class MadLibsFragment extends Fragment {
    FragmentMadLibsBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentMadLibsBinding.inflate(inflater, container, false);

        binding.storyBTN.setOnClickListener(v -> makeStory());

        return binding.getRoot();
    }

    public void makeStory() {
        String name = binding.nameET.getText().toString().trim();
        String adjective = binding.adjectiveET.getText().toString().trim();
        String noun = binding.nounET.getText().toString().trim();
        String pluralNoun = binding.pluralNounET.getText().toString().trim();
        String verb = binding.verbET.getText().toString().trim();
        String place = binding.placeET.getText().toString().trim();
        String animal = binding.animalET.getText().toString().trim();
        String food = binding.foodET.getText().toString().trim();

        if (name.isEmpty() || adjective.isEmpty() || noun.isEmpty() || pluralNoun.isEmpty()
                || verb.isEmpty() || place.isEmpty() || animal.isEmpty() || food.isEmpty()) {
            binding.storyTXT.setText("Please fill in all the words.");
            return;
        }

        String story = "Last weekend " + name + " went on a trip to the zoo. "
                + "The first thing " + name + " saw was a " + adjective + " " + animal
                + " eating a giant bowl of " + food + ". "
                + "Then a zookeeper ran by yelling \"Watch out for the " + pluralNoun + "!\" "
                + "Everyone started to " + verb + " as fast as they could. "
                + name + " hid behind a " + noun + " until it was safe. "
                + "On the way home " + name + " said it was the best trip ever, "
                + "even better than going to " + place + ".";

        binding.storyTXT.setText(story);
    }
}
