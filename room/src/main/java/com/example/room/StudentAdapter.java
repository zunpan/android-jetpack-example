package com.example.room;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    private List<Student> students = new ArrayList<>();
    private OnItemLongClickListener longClickListener;

    public void setStudents(List<Student> students) {
        this.students = students;
        notifyDataSetChanged();
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(Student student);
    }

    public void setOnItemLongClickListener(OnItemLongClickListener listener) {
        this.longClickListener = listener;
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.student_item, parent, false);
        return new StudentViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        Student current = students.get(position);
        holder.textViewName.setText(current.name);
        holder.textViewAge.setText("年龄：" + current.age);
        holder.textViewGender.setText("性别：" + current.gender);

        holder.itemView.setOnLongClickListener(v-> {
            if (longClickListener != null) {
                longClickListener.onItemLongClick(current);
            }
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return students.size();
    }

    static class StudentViewHolder extends RecyclerView.ViewHolder {
        private final TextView textViewName;
        private final TextView textViewAge;
        private final TextView textViewGender;

        public StudentViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewName = itemView.findViewById(R.id.text1);
            textViewAge = itemView.findViewById(R.id.text2);
            textViewGender = itemView.findViewById(R.id.text3);
        }
    }
}
