package com.example.androidportfolio.ui.gng;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.preference.PreferenceManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.androidportfolio.data.FirebaseLeaderboardManager;
import com.example.androidportfolio.data.LocalLeaderboardManager;
import com.example.androidportfolio.databinding.FragmentGngBinding;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;
import java.util.Map;
import java.util.Random;


public class GNG extends Fragment {

    private FragmentGngBinding binding;
    private LocalLeaderboardManager leaderboardManager;
    private FirebaseLeaderboardManager firebaseLeaderboardManager;
    private SharedPreferences sharedPreferences;
    private TextView tvScore, tvGuess, tvHiLo, tvGmOv; private Button btnNG, btnGuess, btnLB;
    private LinearLayout llGNGame; private EditText etNum; private ImageView ivGO;
    int guess = 10; int score = 0; boolean start = false; int secretNum = 0; int rNum = 0;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentGngBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        /////////////////// GNG Code ///////////////////
        sharedPreferences = PreferenceManager.getDefaultSharedPreferences(getContext());
        firebaseLeaderboardManager = new FirebaseLeaderboardManager();
        leaderboardManager = new LocalLeaderboardManager(sharedPreferences);
        tvScore = binding.tvScore; tvGuess = binding.tvGuess;
        tvHiLo = binding.tvHiLo; tvGmOv = binding.tvGmOv;
        btnNG = binding.btnNG; btnGuess = binding.btnGuess; btnLB = binding.btnLeaderboard;
        llGNGame = binding.llGNGame; etNum = binding.etNum; ivGO = binding.ivGO;

        Random ran = new Random();
        clrMain();
        tvGmOv.setVisibility(View.VISIBLE);
        tvGmOv.setTextSize(24); tvGmOv.setText("Welcome to Guess A Number from 1-100, to start a new game press 'NEW GAME'!");
        btnNG.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clrGame();
                llGNGame.setVisibility(View.VISIBLE);
                tvGmOv.setVisibility(View.INVISIBLE);
                ivGO.setVisibility(View.GONE);
                secretNum = ran.nextInt(100)+1;
                //secretNum = 50;
                start = true;
                btnNG.setVisibility(View.INVISIBLE);
            }
        });

        btnGuess.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rNum = Integer.parseInt(etNum.getText().toString());
                if(rNum<secretNum){
                    tvHiLo.setText("Guess Higher!");
                    guess-=1;
                } else if(rNum>secretNum){
                    tvHiLo.setText("Guess Lower!");
                    guess-=1;
                } else if(rNum==secretNum){
                    start = false;
                }
                tvGuess.setText(String.format("Guesses: %s", guess));
                if(!start && rNum==secretNum){
                    llGNGame.setVisibility(View.INVISIBLE);
                    tvGmOv.setVisibility(View.VISIBLE);
                    btnNG.setVisibility(View.VISIBLE);
                    score = 50+(5*guess);
                    tvScore.setText(String.format("Score: %s", score));
                    tvGmOv.setText(String.format("You won in %s Guesses! \n your score was %s!", guess, score));
                    promptForPlayerName(true);
                }
                if(guess == 0){
                    llGNGame.setVisibility(View.INVISIBLE);
                    tvGmOv.setVisibility(View.VISIBLE);
                    ivGO.setVisibility(View.VISIBLE);
                    btnNG.setVisibility(View.VISIBLE);
                    tvGmOv.setTextSize(64);
                    tvGmOv.setText("GAME OVER");
                    promptForPlayerName(false);
                }
            }
        });

        btnLB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showLeaderboard();
            }
        });
        ////////////////// End of Code ////////////////
        return root;
    }
    private void promptForPlayerName(boolean won) {

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Save Your Score");
        builder.setMessage("Enter your name:");

        EditText input = new EditText(getContext());
        input.setHint("Player name");
        input.setText(sharedPreferences.getString("player_name", "0"));
        builder.setView(input);

        builder.setPositiveButton("Save", (dialog, which) -> {
            String playerName = input.getText().toString().trim();
            if (playerName.isEmpty()) {
                playerName = "Anonymous";
            }
            saveScore(won, playerName);
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }
    private void saveScore(boolean won, String playerName) {
        // Save to phone memory
        sharedPreferences.edit().putString("player_name", playerName).apply();
        int highScore = sharedPreferences.getInt("high_score", 0);
        if (score > highScore) {
            sharedPreferences.edit().putInt("high_score", score).apply();
        }

        // Save to local leaderboard
        leaderboardManager.saveScore(playerName, score, won);

        // Save to Firebase
        firebaseLeaderboardManager.saveScore(playerName, score, won, new FirebaseLeaderboardManager.SaveCallback() {
            @Override
            public void onSuccess() {
                Toast.makeText(getContext(), "🎉 Score saved to cloud!", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onFailure(String error) {
                Toast.makeText(getContext(), "Cloud save failed, saved locally instead", Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void showLeaderboard() {
        binding.feedback.setText("Loading leaderboard...");

        firebaseLeaderboardManager.getTopScores(10, new FirebaseLeaderboardManager.LeaderboardCallback() {
            @Override
            public void onSuccess(List<Map<String, Object>> scores) {
                StringBuilder leaderboard = new StringBuilder("🏆 Top 10 Cloud Scores:\n\n");
                if (scores.isEmpty()) {
                    leaderboard.append("No scores yet. Be the first!");
                } else {
                    int rank = 1;
                    for (Map<String, Object> scoreEntry : scores) {
                        String name = (String) scoreEntry.get("playerName");
                        Number scoreNum = (Number) scoreEntry.get("score");
                        long score = scoreNum.longValue();
                        leaderboard.append(rank).append(". ").append(name).append(" - ").append(score).append("\n");
                        rank++;
                    }
                }
                binding.feedback.setText(leaderboard.toString());
            }

            @Override
            public void onFailure(String error) {
                // Fallback to local leaderboard if Firebase fails
                List<Map<String, Object>> topScores = leaderboardManager.getTopScores(10);

                StringBuilder leaderboard = new StringBuilder("📱 Local Top 10 Scores:\n\n");
                if (topScores.isEmpty()) {
                    leaderboard.append("No scores yet. Play a game!");
                } else {
                    int rank = 1;
                    for (Map<String, Object> scoreEntry : topScores) {
                        String name = (String) scoreEntry.get("playerName");
                        Number scoreNum = (Number) scoreEntry.get("score");
                        long score = scoreNum.longValue();
                        leaderboard.append(rank).append(". ").append(name).append(" - ").append(score).append("\n");
                        rank++;
                    }
                }
                binding.feedback.setText(leaderboard.toString());
                Toast.makeText(getContext(), "Showing local scores", Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void clrMain(){
        guess = 10;
        score = 0;
        llGNGame.setVisibility(View.INVISIBLE);
        btnNG.setVisibility(View.VISIBLE);
        etNum.setText("");
        tvScore.setText(String.format("Score: %s", score));
        tvGuess.setText(String.format("Guesses: %s", guess));
    }
    private void clrGame(){
        guess = 10;
        score = 0;
        etNum.setText("");
        tvHiLo.setText("");
        tvScore.setText(String.format("Score: %s", score));
        tvGuess.setText(String.format("Guesses: %s", guess));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
