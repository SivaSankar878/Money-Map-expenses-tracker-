package com.example.moneymapf;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ViewHistoryActivity extends AppCompatActivity {

    Button btnDashboard, btnViewList, btnViewChart, btnViewHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_history);

        btnDashboard = findViewById(R.id.btnDashboard);
        btnViewList = findViewById(R.id.btnViewList);
        btnViewChart = findViewById(R.id.btnViewChart);
        btnViewHistory = findViewById(R.id.btnViewHistory);

        btnDashboard.setOnClickListener(v -> navigateToMainActivity());
        btnViewList.setOnClickListener(v -> navigateToViewListActivity());
        btnViewChart.setOnClickListener(v -> navigateToViewChartActivity());
        btnViewHistory.setOnClickListener(v -> showToast());
    }

    private void navigateToMainActivity() {
        Intent intent = new Intent(ViewHistoryActivity.this, MainActivity.class);
        startActivity(intent);
    }

    private void navigateToViewChartActivity() {
        Intent intent = new Intent(ViewHistoryActivity.this, ViewChartActivity.class);
        startActivity(intent);
    }

    private void navigateToViewListActivity() {
        Intent intent = new Intent(ViewHistoryActivity.this, ViewListActivity.class);
        startActivity(intent);
    }

    private void showToast() {
        Toast.makeText(this, "You are already on History Activity", Toast.LENGTH_SHORT).show();
    }
}