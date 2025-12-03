package com.example.zaliczeniehudyga;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText etName;
    EditText etSurname;
    Spinner spinner;
    EditText etCharAmount;
    CheckBox cbLetterSize;
    CheckBox cbNumbers;
    CheckBox cbSpecialChars;
    Button btnGenerate;
    Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etName = findViewById(R.id.etName);
        etSurname = findViewById(R.id.etSurname);
        etCharAmount = findViewById(R.id.etCharAmount);

        cbLetterSize = findViewById(R.id.cbLetterSize);
        cbNumbers = findViewById(R.id.cbNumbers);
        cbSpecialChars = findViewById(R.id.cbSpecialChars);

        btnGenerate = findViewById(R.id.btnGeneratePassword);
        btnConfirm = findViewById(R.id.btnConfirm);

////        spinner
//        String[] elements = {"Kierownik", "Starszy programista", "Młodszy programista", "Tester"};
//        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, elements);
//        spinner.setAdapter(spinnerAdapter);
    }
}