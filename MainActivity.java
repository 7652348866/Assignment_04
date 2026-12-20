package com.example.studentcounter;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

// First screen: take student name and section, then save in Firestore.
public class MainActivity extends AppCompatActivity {

    private EditText etName, etSection;
    private Button btnSave, btnView;
    private ProgressBar progressBar;
    private TextView tvStatus;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etSection = findViewById(R.id.etSection);
        btnSave = findViewById(R.id.btnSave);
        btnView = findViewById(R.id.btnView);
        progressBar = findViewById(R.id.progressBar);
        tvStatus = findViewById(R.id.tvStatus);

        db = FirebaseFirestore.getInstance();

        btnSave.setOnClickListener(v -> saveStudent());
        btnView.setOnClickListener(v ->
                startActivity(new Intent(this, ViewStudentsActivity.class)));
    }

    private void saveStudent() {
        String name = etName.getText().toString().trim();
        String section = etSection.getText().toString().trim();

        // Validation: empty fields are not saved.
        if (name.isEmpty()) {
            etName.setError("Please enter student name");
            etName.requestFocus();
            return;
        }
        if (section.isEmpty()) {
            etSection.setError("Please enter section");
            etSection.requestFocus();
            return;
        }

        setLoading(true);

        // Counter document keeps the next number in Firestore.
        // Because it is stored in Firestore, it does not reset
        // when the app is closed and opened again.
        DocumentReference counterRef = db.collection("counters").document("studentCounter");

        // Transaction: read counter, create Student-XX document and
        // increase the counter together. If the write fails, the
        // counter is not increased.
        db.runTransaction(transaction -> {
            DocumentSnapshot snapshot = transaction.get(counterRef);
            long nextNumber = 1;
            if (snapshot.exists() && snapshot.getLong("nextNumber") != null) {
                nextNumber = snapshot.getLong("nextNumber");
            }

            String studentId = String.format(Locale.US, "Student-%02d", nextNumber);

            Map<String, Object> student = new HashMap<>();
            student.put("name", name);
            student.put("section", section);

            transaction.set(db.collection("students").document(studentId), student);

            Map<String, Object> counter = new HashMap<>();
            counter.put("nextNumber", nextNumber + 1);
            transaction.set(counterRef, counter);

            return studentId;
        }).addOnSuccessListener(studentId -> {
            setLoading(false);
            tvStatus.setText("Saved successfully as " + studentId);
            Toast.makeText(this, "Saved as " + studentId, Toast.LENGTH_SHORT).show();
            etName.setText("");
            etSection.setText("");
            etName.requestFocus();
        }).addOnFailureListener(e -> {
            setLoading(false);
            tvStatus.setText("Failed to save. Please check internet and try again.");
            Toast.makeText(this, "Save failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
        });
    }

    private void setLoading(boolean loading) {
        progressBar.setVisibility(loading ? View.VISIBLE : View.GONE);
        btnSave.setEnabled(!loading);
        btnView.setEnabled(!loading);
    }
}
