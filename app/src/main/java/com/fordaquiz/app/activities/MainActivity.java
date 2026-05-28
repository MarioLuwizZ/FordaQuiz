package com.fordaquiz.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fordaquiz.app.R;
import com.fordaquiz.app.adapters.SubjectAdapter;
import com.fordaquiz.app.database.DatabaseHelper;
import com.fordaquiz.app.database.SessionManager;
import com.fordaquiz.app.models.Quiz;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private SessionManager session;
    private TextView tvGreeting;

    private static final List<String> SUBJECTS = Arrays.asList("Math", "History", "Science", "English");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        session = SessionManager.getInstance(this);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("");
        }

        tvGreeting = findViewById(R.id.tv_greeting);
        tvGreeting.setText("Hello, " + session.getFirstName() + "!");

        // Setup subject grid
        RecyclerView rvSubjects = findViewById(R.id.rv_subjects);
        rvSubjects.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        SubjectAdapter subjectAdapter = new SubjectAdapter(SUBJECTS, subject -> {
            Intent intent = new Intent(this, QuizListActivity.class);
            intent.putExtra("subject", subject);
            startActivity(intent);
        });
        rvSubjects.setAdapter(subjectAdapter);

        // Setup bottom nav
        BottomNavigationView bottomNav = findViewById(R.id.bottom_nav);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                return true;
            } else if (id == R.id.nav_history) {
                startActivity(new Intent(this, HistoryActivity.class));
                return true;
            } else if (id == R.id.nav_quizzes) {
                startActivity(new Intent(this, QuizListActivity.class));
                return true;
            }
            return false;
        });

        // Load recent quizzes
        RecyclerView rvRecentQuizzes = findViewById(R.id.rv_recent_quizzes);
        rvRecentQuizzes.setLayoutManager(new LinearLayoutManager(this));
        List<Quiz> quizzes = DatabaseHelper.getInstance(this).getAllQuizzes();
        com.fordaquiz.app.adapters.QuizListAdapter adapter = new com.fordaquiz.app.adapters.QuizListAdapter(quizzes, quiz -> {
            Intent intent = new Intent(this, QuizActivity.class);
            intent.putExtra("quiz_id", quiz.getId());
            intent.putExtra("quiz_title", quiz.getTitle());
            intent.putExtra("time_limit", quiz.getTimeLimit());
            startActivity(intent);
        });
        rvRecentQuizzes.setAdapter(adapter);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_logout) {
            confirmLogout();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void confirmLogout() {
        new AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Logout", (dialog, which) -> {
                    session.logout();
                    Intent intent = new Intent(this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
