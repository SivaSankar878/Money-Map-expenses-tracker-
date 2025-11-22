package com.example.moneymapf;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.os.Environment;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.moneymapf.database.DatabaseHelper;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ViewListActivity extends AppCompatActivity {

    Button btnDashboard, btnViewList, btnViewChart, btnViewHistory, btnExportCSV;
    ListView listViewData;
    DatabaseHelper databaseHelper;
    List<String> dataList;
    RecyclerView recyclerView;
    ExpenseAdapter expenseAdapter; // Correct adapter type
    List<Expense> expenseList; // Corrected to List<Expense>

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_list);

        // Initialize views
        btnDashboard = findViewById(R.id.btnDashboard);
        btnViewList = findViewById(R.id.btnViewList);
        btnViewChart = findViewById(R.id.btnViewChart);
        btnViewHistory = findViewById(R.id.btnViewHistory);
        btnExportCSV = findViewById(R.id.btnExportCSV);
        recyclerView = findViewById(R.id.recyclerView);
        listViewData = findViewById(R.id.listViewData);

        // Initialize database helper
        databaseHelper = new DatabaseHelper(this);
        expenseList = new ArrayList<>();
        dataList = new ArrayList<>();

        // Load data and display in both RecyclerView and ListView
        loadExpenses();

        // Set up button listeners
        btnDashboard.setOnClickListener(v -> navigateToMainActivity());
        btnViewList.setOnClickListener(v -> showToast("You are already on View List"));
        btnViewChart.setOnClickListener(v -> navigateToViewChartActivity());
        btnViewHistory.setOnClickListener(v -> navigateToViewHistoryActivity());

        // Export CSV button logic
        btnExportCSV.setOnClickListener(v -> exportDataToCSV());

        // Click listener for ListView items
        listViewData.setOnItemClickListener((parent, view, position, id) -> {
            showToast("Item " + dataList.get(position) + " clicked!");
        });
    }

    private void loadExpenses() {
        List<String> expenses = databaseHelper.getAllExpenses(); // Fetch data as List<String>
        if (expenses != null && !expenses.isEmpty()) {
            expenseList.clear();
            dataList.clear();

            for (String expense : expenses) {
                try {
                    // Ensure the data is in the expected format
                    String[] parts = expense.split("-");
                    if (parts.length < 2) {
                        throw new IllegalArgumentException("Invalid data format: " + expense);
                    }

                    String description = parts[0].trim().replace("Expense:", "").trim();;
                    String amountString = parts[1].trim().replace("Amount:", "").trim(); // Remove "Amount:" prefix
                    double amount = Double.parseDouble(amountString);

                    expenseList.add(new Expense(description, amount));
                    dataList.add(description + " - ₹" + amount);
                } catch (Exception e) {
                    // Log and skip malformed data
                    e.printStackTrace();
                    continue;
                }
            }

            // Set up RecyclerView
            expenseAdapter = new ExpenseAdapter(expenseList);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(expenseAdapter);

            // Set up ListView
            ArrayAdapter<String> listAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dataList);
            listViewData.setAdapter(listAdapter);
        } else {
            showToast("No expenses found");
        }
    }



    private void exportDataToCSV() {
        if (!isExternalStorageWritable()) {
            showToast("External storage is not writable");
            return;
        }

        File file = new File(Environment.getExternalStorageDirectory(), "Expense_Income_Budget_Data.csv");

        try (FileWriter writer = new FileWriter(file)) {
            writer.append("Description,Amount\n");

            for (Expense expense : expenseList) {
                writer.append(expense.getDescription()).append(",").append(String.valueOf(expense.getAmount())).append("\n");
            }

            showToast("Data exported to CSV successfully!");

        } catch (IOException e) {
            showToast("Error exporting data: " + e.getMessage());
        }
    }

    private boolean isExternalStorageWritable() {
        return Environment.MEDIA_MOUNTED.equals(Environment.getExternalStorageState());
    }

    private void navigateToMainActivity() {
        Intent intent = new Intent(ViewListActivity.this, MainActivity.class);
        startActivity(intent);
    }

    private void navigateToViewChartActivity() {
        Intent intent = new Intent(ViewListActivity.this, ViewChartActivity.class);
        startActivity(intent);
    }

    private void navigateToViewHistoryActivity() {
        Intent intent = new Intent(ViewListActivity.this, ViewHistoryActivity.class);
        startActivity(intent);
    }

    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
