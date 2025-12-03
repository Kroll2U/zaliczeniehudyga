package com.example.zaliczeniehudyga;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;
import java.util.Random;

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



        spinner = findViewById(R.id.spinner);
//      spinner
        final String[] activePos = new String[1];
        String[] positions = {"Kierownik", "Starszy programista", "Młodszy programista", "Tester"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, positions);
        spinner.setAdapter(spinnerAdapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                activePos[0] = positions[position];
            }

            @Override
            public void onNothingSelected(AdapterView<?> parentView) {

            }

        });


        //generowanie hasla
        String letters = "abcdefghijklmnoprstuwxyz";
        String allLetters = "ABCDEFGHIJKLMNOPRSTUWXYZ";
        String numbers = "0123456789";
        String specialChars = "!@#$%^&*()_+-=";
        Random r = new Random();
        StringBuilder newPassword = new StringBuilder();



        btnGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                newPassword.setLength(0);
                String charAmountb = etCharAmount.getText().toString();
                int charAmount;
                try {
                    charAmount = Integer.parseInt(charAmountb);
                }
                catch (NumberFormatException e) {
                    charAmount = 0;
                }

                StringBuilder activeChars = new StringBuilder("abcdefghijklmnoprstuwxyz");
                if (cbLetterSize.isChecked()){
                    activeChars.append(allLetters);
                } else if (cbNumbers.isChecked()) {
                    activeChars.append(numbers);
                } else if (cbSpecialChars.isChecked()) {
                    activeChars.append(specialChars);
                }
                for (int i = 0; i < charAmount; i++) {
                    int j = r.nextInt(activeChars.length()+1);
                    newPassword.append(activeChars.charAt(j));
                }
                AlertDialog.Builder dialog1 = new AlertDialog.Builder(MainActivity.this);
                dialog1.setMessage(newPassword);
                dialog1.setTitle("Wygenerowane hasło");
                dialog1.show();
            }
        });

        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nameValue = etName.getText().toString();
                String surnameValue = etSurname.getText().toString();
                String pos = activePos[0];

                if (nameValue.isEmpty() || surnameValue.isEmpty() || pos.isEmpty()){
                    Toast.makeText(MainActivity.this, "Wprowadz poprawne dane", Toast.LENGTH_SHORT).show();
                } else {

                    AlertDialog.Builder dialog2 = new AlertDialog.Builder(MainActivity.this);
                    dialog2.setMessage("Imię: " + nameValue + "\n Nazwisko: " + surnameValue + "\n Stanowisko: " + pos + "\n Hasło: " + newPassword);
                    dialog2.setTitle("Dane pracownika");
                    dialog2.setPositiveButton("Yes", (DialogInterface.OnClickListener) (dialog, which) -> {
                        finish();
                    });
                    dialog2.show();
                }

            }
        });

    }

}