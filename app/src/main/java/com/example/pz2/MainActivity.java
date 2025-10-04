package com.example.pz2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private EditText editText;
    private TextView textView;
    private Button buttonSave, buttonLoad;

    private String savedText = ""; // переменная для хранения текста

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Находим элементы по ID
        editText = findViewById(R.id.editTextText);
        textView = findViewById(R.id.textView);
        buttonSave = findViewById(R.id.button); // Save
        buttonLoad = findViewById(R.id.button2);  // Load

        // Кнопка "Сохранить"
        buttonSave.setOnClickListener(v -> {
            savedText = editText.getText().toString();
        });

        // Кнопка "Загрузить"
        buttonLoad.setOnClickListener(v -> {
            textView.setText(savedText);
        });
    }
}