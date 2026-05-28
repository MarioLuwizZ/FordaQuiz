package com.fordaquiz.app.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.fordaquiz.app.R;
import com.fordaquiz.app.models.QuizResult;

import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder> {

    private List<QuizResult> results;

    public HistoryAdapter(List<QuizResult> results) {
        this.results = results;
    }

    @NonNull
    @Override
    public HistoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_history, parent, false);
        return new HistoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoryViewHolder holder, int position) {
        QuizResult result = results.get(position);
        holder.tvTitle.setText(result.getQuizTitle());
        holder.tvSubject.setText(result.getSubject());
        holder.tvDate.setText(result.getDate());
        holder.tvScore.setText(result.getScore() + "/" + result.getTotal());
        holder.tvDuration.setText(result.getFormattedDuration());

        int pct = result.getPercentage();
        holder.tvPercentage.setText(pct + "%");

        // Color code percentage
        if (pct >= 75) {
            holder.tvPercentage.setTextColor(Color.parseColor("#4CAF50"));
        } else if (pct >= 50) {
            holder.tvPercentage.setTextColor(Color.parseColor("#FF9800"));
        } else {
            holder.tvPercentage.setTextColor(Color.parseColor("#F44336"));
        }
    }

    @Override
    public int getItemCount() { return results.size(); }

    static class HistoryViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvSubject, tvDate, tvScore, tvPercentage, tvDuration;

        HistoryViewHolder(View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_quiz_title);
            tvSubject = itemView.findViewById(R.id.tv_subject);
            tvDate = itemView.findViewById(R.id.tv_date);
            tvScore = itemView.findViewById(R.id.tv_score);
            tvPercentage = itemView.findViewById(R.id.tv_percentage);
            tvDuration = itemView.findViewById(R.id.tv_duration);
        }
    }
}
