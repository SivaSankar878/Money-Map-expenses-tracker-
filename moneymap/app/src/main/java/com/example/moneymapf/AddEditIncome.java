package com.example.moneymapf;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.moneymapf.database.DatabaseHelper;

public class AddEditIncome extends AppCompatActivity {

    EditText etIncomeAmount, etIncomeSource;
    Button btnSaveIncome, btnDeleteIncome;
    DatabaseHelper databaseHelper;
    int incomeId = -1; // To hold the ID of the income if editing

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_income);

        etIncomeAmount = findViewById(R.id.etIncomeAmount);
        etIncomeSource = findViewById(R.id.etIncomeSource);
        btnSaveIncome = findViewById(R.id.btnSaveIncome);
        btnDeleteIncome = findViewById(R.id.btnDeleteIncome);
        databaseHelper = new DatabaseHelper(this);

        // Check if we are editing an existing income
        Intent intent = getIntent();
        if (intent.hasExtra("incomeId")) {
            incomeId = intent.getIntExtra("incomeId", -1);
            loadIncomeData(incomeId);
            btnDeleteIncome.setVisibility(View.VISIBLE); // Show delete button if editing
        }

        btnSaveIncome.setOnClickListener(v -> {
            String amount = etIncomeAmount.getText().toString();
            String source = etIncomeSource.getText().toString();

            if (!amount.isEmpty() && !source.isEmpty()) {
                if (incomeId == -1) {
                    databaseHelper.insertIncome(source, Double.parseDouble(amount));
                    Toast.makeText(this, "Income Saved", Toast.LENGTH_SHORT).show();
                } else {
                    databaseHelper.updateIncome(incomeId, source, Double.parseDouble(amount));
                    Toast.makeText(this, "Income Updated", Toast.LENGTH_SHORT).show();
                }
                finish(); // Go back to previous activity
            } else {
                Toast.makeText(this, "Please fill out all fields!", Toast.LENGTH_SHORT).show();
            }
        });

        btnDeleteIncome.setOnClickListener(v -> {
            if (incomeId != -1) {
                databaseHelper.deleteIncome(incomeId); // Call the delete method
                Toast.makeText(this, "Income Deleted", Toast.LENGTH_SHORT).show();
                finish(); // Go back to previous activity
            } else {
                Toast.makeText(this, "No income to delete", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadIncomeData(int id) {
        Income income = databaseHelper.getIncomeById(id);
        if (income != null) {
            etIncomeAmount.setText(String.valueOf(income.getAmount()));
            etIncomeSource.setText(income.getSource());
        } else {
            Toast.makeText(this, "Income not found", Toast.LENGTH_SHORT).show();
        }
    }
}