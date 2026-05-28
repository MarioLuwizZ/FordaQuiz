package com.fordaquiz.app.activities;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import com.fordaquiz.app.R;
import com.fordaquiz.app.database.DatabaseHelper;
import com.fordaquiz.app.database.SessionManager;
import com.fordaquiz.app.models.Question;
import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class QuizActivity extends AppCompatActivity {

    private TextView tvQuestionNumber, tvQuestionText, tvTimer, tvProgress;
    private MaterialButton btnOptionA, btnOptionB, btnOptionC, btnOptionD;
    private ProgressBar progressBar;
    private LinearLayout layoutOptions;

    private List<Question> questions;
    private int currentIndex = 0;
    private int score = 0;
    private int quizId;
    private String quizTitle;
    private int timeLimitPerQuestion;
    private CountDownTimer countDownTimer;
    private boolean answered = false;
    private long startTime;
    private int totalElapsedSeconds = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        quizId = getIntent().getIntExtra("quiz_id", -1);
        quizTitle = getIntent().getStringExtra("quiz_title");
        timeLimitPerQuestion = getIntent().getIntExtra("time_limit", 30);

        // Views
        tvQuestionNumber = findViewById(R.id.tv_question_number);
        tvQuestionText = findViewById(R.id.tv_question_text);
        tvTimer = findViewById(R.id.tv_timer);
        tvProgress = findViewById(R.id.tv_progress);
        progressBar = findViewById(R.id.progress_bar);
        btnOptionA = findViewById(R.id.btn_option_a);
        btnOptionB = findViewById(R.id.btn_option_b);
        btnOptionC = findViewById(R.id.btn_option_c);
        btnOptionD = findViewById(R.id.btn_option_d);
        layoutOptions = findViewById(R.id.layout_options);

        TextView tvTitle = findViewById(R.id.tv_quiz_title);
        if (tvTitle != null) tvTitle.setText(quizTitle);

        // Back button
        View btnBack = findViewById(R.id.btn_back);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> confirmExit());
        }

        // Load questions
        questions = DatabaseHelper.getInstance(this).getQuestionsByQuizId(quizId);

        if (questions == null || questions.isEmpty()) {
            finish();
            return;
        }

        startTime = System.currentTimeMillis();
        showQuestion(currentIndex);
    }

    private void showQuestion(int index) {
        answered = false;
        Question q = questions.get(index);

        // Update progress
        int total = questions.size();
        tvQuestionNumber.setText(getString(R.string.question_of, index + 1, total));
        tvProgress.setText((index + 1) + "/" + total);
        progressBar.setMax(total);
        progressBar.setProgress(index + 1);

        tvQuestionText.setText(q.getQuestionText());

        // Reset option styles
        resetOptions();

        // Set option texts
        btnOptionA.setText("A.  " + q.getOptionA());
        btnOptionB.setText("B.  " + q.getOptionB());
        btnOptionC.setText("C.  " + q.getOptionC());
        btnOptionD.setText("D.  " + q.getOptionD());

        // Set click listeners
        btnOptionA.setOnClickListener(v -> onOptionSelected("A", q));
        btnOptionB.setOnClickListener(v -> onOptionSelected("B", q));
        btnOptionC.setOnClickListener(v -> onOptionSelected("C", q));
        btnOptionD.setOnClickListener(v -> onOptionSelected("D", q));

        startTimer();
    }

    private void resetOptions() {
        MaterialButton[] buttons = {btnOptionA, btnOptionB, btnOptionC, btnOptionD};
        for (MaterialButton btn : buttons) {
            btn.setBackgroundColor(getResources().getColor(R.color.option_default, getTheme()));
            btn.setTextColor(getResources().getColor(R.color.on_background, getTheme()));
            btn.setStrokeColorResource(R.color.divider);
            btn.setEnabled(true);
        }
    }

    private void onOptionSelected(String selected, Question q) {
        if (answered) return;
        answered = true;

        if (countDownTimer != null) countDownTimer.cancel();

        boolean isCorrect = selected.equals(q.getCorrectAnswer());
        if (isCorrect) score++;

        // Highlight selected & correct
        highlightAnswer(selected, q.getCorrectAnswer());

        // Disable all options
        btnOptionA.setEnabled(false);
        btnOptionB.setEnabled(false);
        btnOptionC.setEnabled(false);
        btnOptionD.setEnabled(false);

        // Show feedback dialog
        showFeedbackDialog(isCorrect, q.getCorrectAnswerText());
    }

    private void highlightAnswer(String selected, String correct) {
        MaterialButton[] buttons = {btnOptionA, btnOptionB, btnOptionC, btnOptionD};
        String[] letters = {"A", "B", "C", "D"};

        for (int i = 0; i < buttons.length; i++) {
            if (letters[i].equals(correct)) {
                buttons[i].setBackgroundColor(getResources().getColor(android.R.color.holo_green_light, getTheme()));
                buttons[i].setTextColor(Color.WHITE);
            } else if (letters[i].equals(selected) && !selected.equals(correct)) {
                buttons[i].setBackgroundColor(getResources().getColor(android.R.color.holo_red_light, getTheme()));
                buttons[i].setTextColor(Color.WHITE);
            }
        }
    }

    private void showFeedbackDialog(boolean isCorrect, String correctAnswerText) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(isCorrect ? "✅ Correct!" : "❌ Incorrect");
        if (!isCorrect) {
            builder.setMessage("The correct answer is:\n" + correctAnswerText);
        } else {
            builder.setMessage("Great job! Keep it up!");
        }
        builder.setPositiveButton("OK", (dialog, which) -> {
            dialog.dismiss();
            moveToNext();
        });
        builder.setCancelable(false);
        builder.show();
    }

    private void moveToNext() {
        currentIndex++;
        if (currentIndex < questions.size()) {
            showQuestion(currentIndex);
        } else {
            finishQuiz();
        }
    }

    private void startTimer() {
        tvTimer.setTextColor(getResources().getColor(R.color.timer_normal, getTheme()));
        if (countDownTimer != null) countDownTimer.cancel();

        countDownTimer = new CountDownTimer(timeLimitPerQuestion * 1000L, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                int secsLeft = (int) (millisUntilFinished / 1000);
                String time = String.format(Locale.getDefault(), "%02d:%02d", secsLeft / 60, secsLeft % 60);
                tvTimer.setText(time);

                // Change color as time runs out
                float ratio = (float) secsLeft / timeLimitPerQuestion;
                if (ratio < 0.25f) {
                    tvTimer.setTextColor(getResources().getColor(R.color.timer_danger, getTheme()));
                } else if (ratio < 0.5f) {
                    tvTimer.setTextColor(getResources().getColor(R.color.timer_warning, getTheme()));
                }
            }

            @Override
            public void onFinish() {
                tvTimer.setText("00:00");
                if (!answered) {
                    answered = true;
                    // Auto-mark wrong
                    btnOptionA.setEnabled(false);
                    btnOptionB.setEnabled(false);
                    btnOptionC.setEnabled(false);
                    btnOptionD.setEnabled(false);
                    Question q = questions.get(currentIndex);
                    highlightAnswer("", q.getCorrectAnswer());
                    showFeedbackDialog(false, q.getCorrectAnswerText());
                }
            }
        }.start();
    }

    private void finishQuiz() {
        long elapsed = (System.currentTimeMillis() - startTime) / 1000;
        String date = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date());

        int userId = SessionManager.getInstance(this).getUserId();
        DatabaseHelper.getInstance(this).saveResult(userId, quizId, score, questions.size(), date, (int) elapsed);

        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra("score", score);
        intent.putExtra("total", questions.size());
        intent.putExtra("quiz_id", quizId);
        intent.putExtra("quiz_title", quizTitle);
        intent.putExtra("duration", (int) elapsed);
        startActivity(intent);
        finish();
    }

    private void confirmExit() {
        if (countDownTimer != null) countDownTimer.cancel();
        new AlertDialog.Builder(this)
                .setTitle("Exit Quiz?")
                .setMessage("Your progress will be lost.")
                .setPositiveButton("Exit", (d, w) -> finish())
                .setNegativeButton("Continue", (d, w) -> {
                    if (!answered) startTimer();
                })
                .show();
    }

    @Override
    public void onBackPressed() {
        confirmExit();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) countDownTimer.cancel();
    }
}
