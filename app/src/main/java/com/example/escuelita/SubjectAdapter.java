package com.example.escuelita;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class SubjectAdapter extends RecyclerView.Adapter<SubjectAdapter.ViewHolder> {

    private ArrayList<SubjectModel> subjects;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(SubjectModel subject);
    }

    public SubjectAdapter(ArrayList<SubjectModel> subjects, OnItemClickListener listener) {
        this.subjects = subjects;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_subject, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SubjectModel subject = subjects.get(position);
        holder.txtCode.setText("Code: " + subject.getCode());
        holder.txtName.setText("Name: " + subject.getName());
        holder.txtCredits.setText("Credits: " + subject.getCredits());

        holder.itemView.setOnClickListener(v -> listener.onItemClick(subject));
    }

    @Override
    public int getItemCount() {
        return subjects.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtCode, txtName, txtCredits;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtCode = itemView.findViewById(R.id.txtCode);
            txtName = itemView.findViewById(R.id.txtName);
            txtCredits = itemView.findViewById(R.id.txtCredits);
        }
    }
}

