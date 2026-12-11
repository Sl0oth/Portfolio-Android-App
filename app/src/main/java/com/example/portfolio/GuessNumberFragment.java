package com.example.portfolio;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.example.portfolio.databinding.FragmentGuessNumberBinding;

public class GuessNumberFragment extends Fragment {
    FragmentGuessNumberBinding binding;
    SharedPreferences prefs;
    int secretNumber;
    int strikes;
    int score = 0;
    int highScore;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentGuessNumberBinding.inflate(inflater, container, false);

        // Load the saved high score so it stays after the app is closed.
        prefs = requireActivity().getSharedPreferences("portfolio", Context.MODE_PRIVATE);
        highScore = prefs.getInt("highScore", 0);
        binding.highScoreTXT.setText("High Score: " + highScore);

        newGame();

        binding.guessBTN.setOnClickListener(v -> {
            String guessText = binding.guessET.getText().toString().trim();
            if (guessText.isEmpty()) {
                binding.guessET.setError("Enter a number");
                return;
            }
            int guess = Integer.parseInt(guessText);
            if (guess < 1 || guess > 100) {
                binding.guessET.setError("Pick 1 to 100");
                return;
            }
            binding.guessET.setText("");

            if (guess == secretNumber) {
                // 50 points for winning plus 5 for every strike left.
                int roundScore = 50 + (strikes * 5);
                score = score + roundScore;
                binding.feedbackTXT.setText("You got it! It was " + secretNumber + ". +" + roundScore + " points!");
                binding.resultIMG.setImageResource(R.drawable.trophy);
                binding.resultIMG.setVisibility(View.VISIBLE);

                // Save a new high score.
                if (score > highScore) {
                    highScore = score;
                    prefs.edit().putInt("highScore", highScore).apply();
                    binding.highScoreTXT.setText("High Score: " + highScore);
                }
                newGame();
            } else {
                strikes--;
                binding.resultIMG.setVisibility(View.GONE);
                if (guess > secretNumber) {
                    binding.feedbackTXT.setText("Too high!");
                } else {
                    binding.feedbackTXT.setText("Too low!");
                }

                if (strikes == 0) {
                    binding.feedbackTXT.setText("Game Over! The number was " + secretNumber + ".");
                    binding.resultIMG.setImageResource(R.drawable.game_over);
                    binding.resultIMG.setVisibility(View.VISIBLE);
                    binding.guessBTN.setEnabled(false);
                }
            }

            binding.strikesTXT.setText("Strikes: " + strikes);
            binding.scoreTXT.setText("Score: " + score);
        });

        binding.newGameBTN.setOnClickListener(v -> {
            score = 0;
            newGame();
            binding.feedbackTXT.setText("Make your first guess!");
            binding.resultIMG.setVisibility(View.GONE);
        });

        return binding.getRoot();
    }

    // Pick a new number and reset the strikes.
    public void newGame() {
        secretNumber = (int) (Math.random() * 100) + 1;
        strikes = 10;
        binding.guessBTN.setEnabled(true);
        binding.strikesTXT.setText("Strikes: " + strikes);
        binding.scoreTXT.setText("Score: " + score);
    }
}
