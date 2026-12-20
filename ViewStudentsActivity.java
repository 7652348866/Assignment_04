package com.example.studentcounter;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FieldPath;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

// Second screen: read all students from Firestore and show them in a list.
public class ViewStudentsActivity extends AppCompatActivity {

    private RecyclerView recyclerStudents;
    private TextView tvEmpty;
    private final List<Student> studentList = new ArrayList<>();
    private StudentAdapter adapter;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_students);

        recyclerStudents = findViewById(R.id.recyclerStudents);
        tvEmpty = findViewById(R.id.tvEmpty);
        Button btnRefresh = findViewById(R.id.btnRefresh);

        db = FirebaseFirestore.getInstance();
        adapter = new StudentAdapter(studentList);
        recyclerStudents.setLayoutManager(new LinearLayoutManager(this));
        recyclerStudents.setAdapter(adapter);

        btnRefresh.setOnClickListener(v -> loadStudents());
        loadStudents();
    }

    private void loadStudents() {
        // orderBy document ID keeps Student-01, Student-02, Student-03 in order.
        db.collection("students")
                .orderBy(FieldPath.documentId())
                .get()
                .addOnSuccessListener(querySnapshot -> {
                    studentList.clear();
                    for (QueryDocumentSnapshot document : querySnapshot) {
                        String id = document.getId();
                        String name = document.getString("name");
                        String section = document.getString("section");
                        studentList.add(new Student(id,
                                name == null ? "" : name,
                                section == null ? "" : section));
                    }
                    adapter.notifyDataSetChanged();
                    tvEmpty.setVisibility(studentList.isEmpty() ? View.VISIBLE : View.GONE);
                })
                .addOnFailureListener(e -> {
                    tvEmpty.setVisibility(View.VISIBLE);
                    tvEmpty.setText("Could not load records. Please check internet.");
                    Toast.makeText(this, "Read failed: " + e.getMessage(),
                            Toast.LENGTH_LONG).show();
                });
    }
}
