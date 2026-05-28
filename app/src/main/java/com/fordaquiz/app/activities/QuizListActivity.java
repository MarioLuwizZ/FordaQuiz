package com.fordaquiz.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fordaquiz.app.R;
import com.fordaquiz.app.adapters.QuizListAdapter;
import com.fordaquiz.app.database.DatabaseHelper;
import com.fordaquiz.app.models.Quiz;

import java.util.List;

public class QuizListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_list);

        String subject = getIntent().getStringExtra("subject");

        TextView tvTitle = findViewById(R.id.tv_title);
        if (subject != null) {
            tvTitle.setText(subject + " Quizzes");
        } else {
            tvTitle.setText("All Quizzes");
        }

        // Back button
        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        RecyclerView rv = findViewById(R.id.rv_quizzes);
        rv.setLayoutManager(new LinearLayoutManager(this));

        DatabaseHelper db = DatabaseHelper.getInstance(this);
        List<Quiz> quizzes = (subject != null) ?
                db.getQuizzesBySubject(subject) : db.getAllQuizzes();

        QuizListAdapter adapter = new QuizListAdapter(quizzes, quiz -> {
            Intent intent = new Intent(this, QuizActivity.class);
            intent.putExtra("quiz_id", quiz.getId());
            intent.putExtra("quiz_title", quiz.getTitle());
            intent.putExtra("time_limit", quiz.getTimeLimit());
            startActivity(intent);
        });
        rv.setAdapter(adapter);
    }
}
