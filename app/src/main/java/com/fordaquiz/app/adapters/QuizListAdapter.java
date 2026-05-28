package com.fordaquiz.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.fordaquiz.app.R;
import com.fordaquiz.app.models.Quiz;
import com.google.android.material.button.MaterialButton;

import java.util.List;

public class QuizListAdapter extends RecyclerView.Adapter<QuizListAdapter.QuizViewHolder> {

    public interface OnQuizClickListener {
        void onQuizClick(Quiz quiz);
    }

    private List<Quiz> quizzes;
    private OnQuizClickListener listener;

    public QuizListAdapter(List<Quiz> quizzes, OnQuizClickListener listener) {
        this.quizzes = quizzes;
        this.listener = listener;
    }

    @NonNull
    @Override
    public QuizViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_quiz, parent, false);
        return new QuizViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QuizViewHolder holder, int position) {
        Quiz quiz = quizzes.get(position);
        holder.tvTitle.setText(quiz.getTitle());
        holder.tvSubject.setText(quiz.getSubject());
        holder.tvDescription.setText(quiz.getDescription());
        holder.tvTimer.setText(quiz.getTimeLimit() + "s per question");
        holder.btnStart.setOnClickListener(v -> listener.onQuizClick(quiz));
        holder.itemView.setOnClickListener(v -> listener.onQuizClick(quiz));
    }

    @Override
    public int getItemCount() { return quizzes.size(); }

    static class QuizViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvSubject, tvDescription, tvTimer;
        MaterialButton btnStart;

        QuizViewHolder(View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_quiz_title);
            tvSubject = itemView.findViewById(R.id.tv_subject);
            tvDescription = itemView.findViewById(R.id.tv_description);
            tvTimer = itemView.findViewById(R.id.tv_timer);
            btnStart = itemView.findViewById(R.id.btn_start);
        }
    }
}
