package com.example.moneymapf;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.moneymapf.database.DatabaseHelper;

public class AddEditExpense extends AppCompatActivity {

    EditText etExpenseAmount, etExpenseDescription;
    Button btnSaveExpense, btnDeleteExpense;
    DatabaseHelper databaseHelper;
    int expenseId = -1; // To hold the ID of the expense if editing

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_expense);

        etExpenseAmount = findViewById(R.id.etExpenseAmount);
        etExpenseDescription = findViewById(R.id.etExpenseDescription);
        btnSaveExpense = findViewById(R.id.btnSaveExpense);
        btnDeleteExpense = findViewById(R.id.btnDeleteExpense);
        databaseHelper = new DatabaseHelper(this);

        // Check if we are editing an existing expense
        Intent intent = getIntent();
        if (intent.hasExtra("expenseId")) {
            expenseId = intent.getIntExtra("expenseId", -1);
            loadExpenseData(expenseId);
            btnDeleteExpense.setVisibility(View.VISIBLE); // Show delete button if editing
        }

        btnSaveExpense.setOnClickListener(v -> {
            String amount = etExpenseAmount.getText().toString();
            String description = etExpenseDescription.getText().toString();

            if (!amount.isEmpty() && !description.isEmpty()) {
                if (expenseId == -1) {
                    databaseHelper.insertExpense(description, Double.parseDouble(amount));
                    Toast.makeText(this, "Expense Saved", Toast.LENGTH_SHORT).show();
                } else {
                    databaseHelper.updateExpense(expenseId, description, Double.parseDouble(amount));
                    Toast.makeText(this, "Expense Updated", Toast.LENGTH_SHORT).show();
                }
                finish(); // Go back to previous activity
            } else {
                Toast.makeText(this, "Please fill out all fields!", Toast.LENGTH_SHORT).show();
            }
        });

        btnDeleteExpense.setOnClickListener(v -> {
            if (expenseId != -1) {
                databaseHelper.deleteExpense(expenseId); // Call the delete method
                Toast.makeText(this, "Expense Deleted", Toast.LENGTH_SHORT).show();
                finish(); // Go back to previous activity
            } else {
                Toast.makeText(this, "No expense to delete", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadExpenseData(int id) {
        Expense expense = databaseHelper.getExpenseById(id);
        if (expense != null) {
            etExpenseAmount.setText(String.valueOf(expense.getAmount()));
            etExpenseDescription.setText(expense.getDescription());
        } else {
            Toast.makeText(this, "Expense not found", Toast.LENGTH_SHORT).show();
        }
    }
}