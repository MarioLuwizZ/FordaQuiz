package com.fordaquiz.app.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.fordaquiz.app.R;

import java.util.List;

public class SubjectAdapter extends RecyclerView.Adapter<SubjectAdapter.SubjectViewHolder> {

    public interface OnSubjectClickListener {
        void onSubjectClick(String subject);
    }

    private List<String> subjects;
    private OnSubjectClickListener listener;

    private static final String[] SUBJECT_EMOJIS = {"➕", "📜", "🔬", "📝"};

    public SubjectAdapter(List<String> subjects, OnSubjectClickListener listener) {
        this.subjects = subjects;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SubjectViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_subject, parent, false);
        return new SubjectViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SubjectViewHolder holder, int position) {
        String subject = subjects.get(position);
        holder.tvSubject.setText(subject);
        String emoji = position < SUBJECT_EMOJIS.length ? SUBJECT_EMOJIS[position] : "📚";
        holder.tvEmoji.setText(emoji);
        holder.itemView.setOnClickListener(v -> listener.onSubjectClick(subject));
    }

    @Override
    public int getItemCount() { return subjects.size(); }

    static class SubjectViewHolder extends RecyclerView.ViewHolder {
        TextView tvSubject, tvEmoji;
        SubjectViewHolder(View itemView) {
            super(itemView);
            tvSubject = itemView.findViewById(R.id.tv_subject);
            tvEmoji = itemView.findViewById(R.id.tv_emoji);
        }
    }
}
