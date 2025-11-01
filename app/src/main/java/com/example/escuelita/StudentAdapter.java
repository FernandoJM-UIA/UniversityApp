package com.example.escuelita;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.ViewHolder> {

    public interface OnStudentClickListener {
        void onStudentClick(StudentModel student);
    }

    private ArrayList<StudentModel> studentList;
    private OnStudentClickListener listener;

    public StudentAdapter(ArrayList<StudentModel> studentList, OnStudentClickListener listener){
        this.studentList = studentList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_student_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position){
        StudentModel student = studentList.get(position);
        holder.tvName.setText(student.firstName + " " + student.lastName);
        holder.tvDetails.setText(student.gender + " | " + student.birthdate);
        holder.itemView.setOnClickListener(v -> listener.onStudentClick(student));
    }

    @Override
    public int getItemCount() {
        return studentList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        TextView tvName, tvDetails;

        public ViewHolder(@NonNull View itemView){
            super(itemView);
            tvName = itemView.findViewById(R.id.tvStudentName);
            tvDetails = itemView.findViewById(R.id.tvStudentDetails);
        }
    }
}
