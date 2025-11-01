package com.example.escuelita;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class SearchStudentAdapter extends RecyclerView.Adapter<SearchStudentAdapter.ViewHolder> {

    private final List<SearchStudentModel> subjectGrades;
    private final Context context; // Added context

    public SearchStudentAdapter(Context context, List<SearchStudentModel> subjectGrades) {
        this.context = context;   // store context
        this.subjectGrades = subjectGrades;

        // Show toast if list is empty
        if (subjectGrades.isEmpty()) {
            Toast.makeText(context, "No subject to show", Toast.LENGTH_SHORT).show();
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_subject_grade, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SearchStudentModel sg = subjectGrades.get(position);
        holder.tvSubjectName.setText(sg.getSubjectName());
        holder.tvSubjectCode.setText(sg.getSubjectCode());
        holder.tvGrade.setText("Grade: " + sg.getGrade());
    }

    @Override
    public int getItemCount() {
        return subjectGrades.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        MaterialCardView card;
        TextView tvSubjectName, tvSubjectCode, tvGrade;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            card = itemView.findViewById(R.id.cardSubjectGrade);
            tvSubjectName = itemView.findViewById(R.id.tvSubjectName);
            tvSubjectCode = itemView.findViewById(R.id.tvSubjectCode);
            tvGrade = itemView.findViewById(R.id.tvGrade);
        }
    }
}
