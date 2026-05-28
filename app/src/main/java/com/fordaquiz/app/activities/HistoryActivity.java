package com.fordaquiz.app.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fordaquiz.app.R;
import com.fordaquiz.app.adapters.HistoryAdapter;
import com.fordaquiz.app.database.DatabaseHelper;
import com.fordaquiz.app.database.SessionManager;
import com.fordaquiz.app.models.QuizResult;

import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        int userId = SessionManager.getInstance(this).getUserId();
        List<QuizResult> results = DatabaseHelper.getInstance(this).getResultsByUser(userId);

        RecyclerView rv = findViewById(R.id.rv_history);
        rv.setLayoutManager(new LinearLayoutManager(this));

        TextView tvEmpty = findViewById(R.id.tv_empty);

        if (results.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            rv.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            rv.setVisibility(View.VISIBLE);
            HistoryAdapter adapter = new HistoryAdapter(results);
            rv.setAdapter(adapter);
        }
    }
}
