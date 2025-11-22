package com.example.moneymapf;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.moneymapf.database.DatabaseHelper;

public class AddEditBudget extends AppCompatActivity {

    EditText etBudgetAmount, etBudgetDescription;
    Button btnSaveBudget, btnDeleteBudget;
    DatabaseHelper databaseHelper;
    int budgetId = -1; // To hold the ID of the budget if editing

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_budget);

        etBudgetAmount = findViewById(R.id.etBudgetAmount);
        etBudgetDescription = findViewById(R.id.etBudgetDescription);
        btnSaveBudget = findViewById(R.id.btnSaveBudget);
        btnDeleteBudget = findViewById(R.id.btnDeleteBudget);
        databaseHelper = new DatabaseHelper(this);



        // Check if we are editing an existing budget
        Intent intent = getIntent();
        if (intent.hasExtra("budgetId")) {
            budgetId = intent.getIntExtra("budgetId", -1);
            loadBudgetData(budgetId);
            btnDeleteBudget.setVisibility(View.VISIBLE); // Show delete button if editing
        }

        btnSaveBudget.setOnClickListener(v -> {
            String amount = etBudgetAmount.getText().toString();
            String description = etBudgetDescription.getText().toString();

            if (!amount.isEmpty() && !description.isEmpty()) {
                if (budgetId == -1) {
                    databaseHelper.insertBudget(description, Double.parseDouble(amount));
                    Toast.makeText(this, "Budget Saved", Toast.LENGTH_SHORT).show();
                } else {
                    databaseHelper.updateBudget(budgetId, description, Double.parseDouble(amount));
                    Toast.makeText(this, "Budget Updated", Toast.LENGTH_SHORT).show();
                }
                finish(); // Go back to previous activity
            } else {
                Toast.makeText(this, "Please fill out all fields!", Toast.LENGTH_SHORT).show();
            }
        });

        btnDeleteBudget.setOnClickListener(v -> {
            if (budgetId != -1) {
                databaseHelper.deleteBudget(budgetId); // Call the delete method
                Toast.makeText(this, "Budget Deleted", Toast.LENGTH_SHORT).show();
                finish(); // Go back to previous activity
            } else {
                Toast.makeText(this, "No budget to delete", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadBudgetData(int id) {
        Budget budget = databaseHelper.getBudgetById(id);
        if (budget != null) {
            etBudgetAmount.setText(String.valueOf(budget.getAmount()));
        } else {
            Toast.makeText(this, "Budget not found", Toast.LENGTH_SHORT).show();
        }
    }
}