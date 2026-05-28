package com.fordaquiz.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.fordaquiz.app.R;
import com.google.android.material.button.MaterialButton;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        int score = getIntent().getIntExtra("score", 0);
        int total = getIntent().getIntExtra("total", 0);
        int quizId = getIntent().getIntExtra("quiz_id", -1);
        String quizTitle = getIntent().getStringExtra("quiz_title");
        int duration = getIntent().getIntExtra("duration", 0);

        TextView tvScore = findViewById(R.id.tv_score);
        TextView tvTotal = findViewById(R.id.tv_total);
        TextView tvTitle = findViewById(R.id.tv_quiz_title);
        TextView tvPercentage = findViewById(R.id.tv_percentage);
        TextView tvMessage = findViewById(R.id.tv_message);
        TextView tvDuration = findViewById(R.id.tv_duration);
        MaterialButton btnTryAgain = findViewById(R.id.btn_try_again);
        MaterialButton btnGoHome = findViewById(R.id.btn_go_home);

        tvScore.setText(String.valueOf(score));
        tvTotal.setText("/ " + total);
        tvTitle.setText(quizTitle);

        int pct = total > 0 ? (int) Math.round((double) score / total * 100) : 0;
        tvPercentage.setText(pct + "%");

        // Duration
        int mins = duration / 60;
        int secs = duration % 60;
        tvDuration.setText(String.format("Time: %02d:%02d", mins, secs));

        // Message based on score
        if (pct >= 90) {
            tvMessage.setText("🏆 Outstanding! Excellent work!");
        } else if (pct >= 75) {
            tvMessage.setText("🎉 Great job! Keep it up!");
        } else if (pct >= 50) {
            tvMessage.setText("👍 Good effort! Room to improve.");
        } else {
            tvMessage.setText("📚 Keep studying! You can do it!");
        }

        btnTryAgain.setOnClickListener(v -> {
            finish(); // Go back to quiz list, let them re-select
        });

        btnGoHome.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        startActivity(intent);
        finish();
    }
}
