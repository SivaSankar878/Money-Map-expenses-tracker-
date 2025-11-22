package com.example.moneymapf;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnAddEditExpense, btnAddEditIncome, btnAddEditBudget;
    Button btnDashboard, btnViewList, btnViewChart, btnViewHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize buttons
        btnAddEditExpense = findViewById(R.id.btnAddEditExpense);
        btnAddEditIncome = findViewById(R.id.btnAddEditIncome);
        btnAddEditBudget = findViewById(R.id.btnAddEditBudget);


        btnDashboard = findViewById(R.id.btnDashboard);
        btnViewList = findViewById(R.id.btnViewList);
        btnViewChart = findViewById(R.id.btnViewChart);
        btnViewHistory = findViewById(R.id.btnViewHistory);

        // Set click listeners for top buttons
        btnAddEditExpense.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditExpense.class);
            startActivity(intent);
        });

        btnAddEditIncome.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditIncome.class);
            startActivity(intent);
        });

        btnAddEditBudget.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddEditBudget.class);
            startActivity(intent);
        });

        // Set click listeners for bottom navigation buttons
        btnDashboard.setOnClickListener(v -> {
            // Prevent navigating to MainActivity if already there
            showToast();
        });

        btnViewList.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ViewListActivity.class);
            startActivity(intent);
        });

        btnViewChart.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ViewChartActivity.class);
            startActivity(intent);
        });

        btnViewHistory.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ViewHistoryActivity.class);
            startActivity(intent);
        });
    }

    private void showToast() {
        Toast.makeText(this, "You are already on the Dashboard", Toast.LENGTH_SHORT).show();
    }
}