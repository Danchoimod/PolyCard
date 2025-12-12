package com.lastfomstudio.PolyCard.ui;

import static com.lastfomstudio.PolyCard.utils.FileHelper.generateStudentCardHtml;
import static com.lastfomstudio.PolyCard.utils.FileHelper.saveAndOpenHtml;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.lastfomstudio.PolyCard.R;
import com.lastfomstudio.PolyCard.databinding.ActivityMainBinding;


public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnGetCard.setOnClickListener(v -> {
            String studentId = binding.etStudentId.getText().toString();
            String fullName = binding.etFullName.getText().toString();
            String email = binding.etEmail.getText().toString();

            if (!studentId.isEmpty() && !fullName.isEmpty()) {
                String htmlContent = generateStudentCardHtml(studentId, fullName,email);
                saveAndOpenHtml(MainActivity.this, htmlContent, studentId);
            } else {
                Toast.makeText(MainActivity.this, "Vui lòng điền đầy đủ Mã Sinh Viên và Họ Tên.", Toast.LENGTH_SHORT).show();
            }
        });

    }
}