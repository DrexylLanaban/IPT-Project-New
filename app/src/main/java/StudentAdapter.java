package com.example.iptproject;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Map;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    private final List<Map.Entry<String, MainActivity.Student>> studentList;
    private int highlightedPosition = -1;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onEditClick(int position);
        void onDeleteClick(int position);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public StudentAdapter(List<Map.Entry<String, MainActivity.Student>> studentList) {
        this.studentList = studentList;
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_student, parent, false);
        return new StudentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        Map.Entry<String, MainActivity.Student> entry = studentList.get(position);
        MainActivity.Student student = entry.getValue();
        holder.tvStudentName.setText("Student " + (position + 1));
        holder.tvStudentId.setText("ID: " + student.id);

        if (position == highlightedPosition) {
            holder.itemContainer.setBackgroundColor(Color.parseColor("#A9C6F5")); // Highlight color
        } else {
            holder.itemContainer.setBackgroundColor(Color.TRANSPARENT);
        }
    }

    @Override
    public int getItemCount() {
        return studentList.size();
    }

    public void setHighlightedPosition(int position) {
        this.highlightedPosition = position;
        notifyDataSetChanged();
    }

     class StudentViewHolder extends RecyclerView.ViewHolder {
        TextView tvStudentName, tvStudentId;
        ImageButton btnEdit, btnDelete;
        ConstraintLayout itemContainer;

        public StudentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvStudentName = itemView.findViewById(R.id.tvStudentName);
            tvStudentId = itemView.findViewById(R.id.tvStudentId);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
            itemContainer = itemView.findViewById(R.id.item_container);

            btnEdit.setOnClickListener(v -> {
                if (listener != null) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        listener.onEditClick(position);
                    }
                }
            });

            btnDelete.setOnClickListener(v -> {
                if (listener != null) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        listener.onDeleteClick(position);
                    }
                }
            });
        }
    }
}
