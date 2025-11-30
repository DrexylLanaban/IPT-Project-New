package com.example.iptproject;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity implements StudentAdapter.OnItemClickListener {

    private EditText etIdNumberInput;
    private Button btnSubmit;
    private RecyclerView recyclerView;
    private StudentAdapter studentAdapter;

    private HashMap<String, Student> studentDatabase;
    private List<Map.Entry<String, Student>> studentList;

    public static class Student {
        public String name;
        public String id;

        public Student(String name, String id) {
            this.name = name;
            this.id = id;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        etIdNumberInput = findViewById(R.id.etIdNumberInput);
        btnSubmit = findViewById(R.id.btnSubmit);
        recyclerView = findViewById(R.id.recyclerView);

        // Populate mock data
        populateStudentDatabase();

        // Set up RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        studentList = new ArrayList<>(studentDatabase.entrySet());
        studentAdapter = new StudentAdapter(studentList);
        studentAdapter.setOnItemClickListener(this);
        recyclerView.setAdapter(studentAdapter);

        // Set button click listener
        btnSubmit.setOnClickListener(v -> {
            String inputId = etIdNumberInput.getText().toString().trim();
            searchAndHighlightStudent(inputId);
        });
    }

    private void populateStudentDatabase() {
        studentDatabase = new HashMap<>();
        studentDatabase.put("2024001", new Student("John Doe", "2024001"));
        studentDatabase.put("2024002", new Student("Jane Smith", "2024002"));
        studentDatabase.put("2024003", new Student("Peter Jones", "2024003"));
    }

    private void searchAndHighlightStudent(String id) {
        int position = -1;
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getKey().equals(id)) {
                position = i;
                break;
            }
        }

        if (position != -1) {
            studentAdapter.setHighlightedPosition(position);
            recyclerView.scrollToPosition(position);
        } else {
            studentAdapter.setHighlightedPosition(-1); // Clear highlight
            Toast.makeText(this, "ID not found.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onEditClick(int position) {
        Map.Entry<String, Student> entry = studentList.get(position);
        Student student = entry.getValue();

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Edit Student Name");

        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        input.setText(student.name);
        builder.setView(input);

        builder.setPositiveButton("Save", (dialog, which) -> {
            String newName = input.getText().toString().trim();
            if (!newName.isEmpty()) {
                student.name = newName;
                studentAdapter.notifyItemChanged(position);
                Toast.makeText(this, "Student name updated", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Name cannot be empty", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    @Override
    public void onDeleteClick(int position) {
        Map.Entry<String, Student> entry = studentList.get(position);
        String studentId = entry.getKey();

        new AlertDialog.Builder(this)
                .setTitle("Delete Student")
                .setMessage("Are you sure you want to delete this student?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    studentDatabase.remove(studentId);
                    studentList.remove(position);
                    studentAdapter.notifyItemRemoved(position);
                    studentAdapter.notifyItemRangeChanged(position, studentList.size());
                    Toast.makeText(this, "Student deleted", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
