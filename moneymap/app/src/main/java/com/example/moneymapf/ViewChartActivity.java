package com.example.moneymapf;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;

import java.util.ArrayList;
import java.util.List;

import com.example.moneymapf.database.DatabaseHelper;

public class ViewChartActivity extends AppCompatActivity {

    Button btnDashboard, btnViewList, btnViewChart, btnViewHistory;
    PieChart pieChart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chart_view);

        // Initialize Buttons
        btnDashboard = findViewById(R.id.btnDashboard);
        btnViewList = findViewById(R.id.btnViewList);
        btnViewChart = findViewById(R.id.btnViewChart);
        btnViewHistory = findViewById(R.id.btnViewHistory);

        // Initialize PieChart
        pieChart = findViewById(R.id.pieChart);

        // Set up Button Click Listeners
        btnDashboard.setOnClickListener(v -> {
            Intent intent = new Intent(ViewChartActivity.this, MainActivity.class);
            startActivity(intent);
        });

        btnViewList.setOnClickListener(v -> {
            Intent intent = new Intent(ViewChartActivity.this, ViewListActivity.class);
            startActivity(intent);
        });

        btnViewChart.setOnClickListener(v -> showToast());

        btnViewHistory.setOnClickListener(v -> {
            Intent intent = new Intent(ViewChartActivity.this, ViewHistoryActivity.class);
            startActivity(intent);
        });

        // Load data for PieChart
        loadPieChartData();
    }

    private void loadPieChartData() {
        // Assume budgetTable contains descriptions and amounts fetched from the database
        DatabaseHelper databaseHelper = new DatabaseHelper(this);
        List<Budget> budgets = databaseHelper.getAllBudgets();

        List<PieEntry> entries = new ArrayList<>();
        for (Budget budget : budgets) {
            entries.add(new PieEntry((float) budget.getAmount(), budget.getCategory()));
        }

        PieDataSet dataSet = new PieDataSet(entries, "Budget Breakdown");
        dataSet.setColors(new int[]{Color.RED, Color.BLUE, Color.GREEN, Color.YELLOW, Color.MAGENTA});
        dataSet.setValueTextColor(Color.WHITE);
        dataSet.setValueTextSize(14f);

        PieData pieData = new PieData(dataSet);
        pieChart.setData(pieData);
        pieChart.setCenterText("Budget Distribution");
        pieChart.setCenterTextColor(Color.BLACK);
        pieChart.setCenterTextSize(16f);
        pieChart.setHoleRadius(40f);
        pieChart.setTransparentCircleRadius(45f);
        pieChart.animateY(1000);
        pieChart.invalidate();
    }

    private void showToast() {
        Toast.makeText(this, "You are already on Chart Activity", Toast.LENGTH_SHORT).show();
    }
}
