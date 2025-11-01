package com.example.escuelita;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class GradesAdapter extends RecyclerView.Adapter<GradesAdapter.GradeViewHolder> {
    private List<GradeModel> grades;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(GradeModel grade);
    }

    public GradesAdapter(List<GradeModel> grades, OnItemClickListener listener){
        this.grades = grades;
        this.listener = listener;
    }

    @NonNull
    @Override
    public GradeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.card_grade, parent, false);
        return new GradeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GradeViewHolder holder, int position){
        GradeModel grade = grades.get(position);
        holder.bind(grade, listener);
    }

    @Override
    public int getItemCount() { return grades.size(); }

    static class GradeViewHolder extends RecyclerView.ViewHolder {
        TextView txtSubject, txtStudent, txtGrade;
        public GradeViewHolder(@NonNull View itemView){
            super(itemView);
            txtSubject = itemView.findViewById(R.id.txtCardSubject);
            txtStudent = itemView.findViewById(R.id.txtCardStudent);
            txtGrade = itemView.findViewById(R.id.txtCardGrade);
        }
        public void bind(GradeModel grade, OnItemClickListener listener){
            txtSubject.setText(grade.getSubject());
            txtStudent.setText(grade.getStudent());
            txtGrade.setText(String.valueOf(grade.getGrade()));
            itemView.setOnClickListener(v -> listener.onItemClick(grade));
        }
    }
}
