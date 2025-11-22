package com.example.moneymapf.database;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import com.example.moneymapf.Budget;
import com.example.moneymapf.Expense;
import com.example.moneymapf.Income;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "money_map.db";
    private static final int DATABASE_VERSION = 1; // Increment version to trigger onUpgrade

    private static final String TABLE_EXPENSES = "expenses";
    private static final String TABLE_INCOMES = "incomes";
    private static final String TABLE_BUDGETS = "budgets";

    private static final String COLUMN_ID = "id";
    private static final String COLUMN_DESCRIPTION = "description";
    private static final String COLUMN_AMOUNT = "amount";
    private static final String COLUMN_SOURCE = "source";
    private static final String COLUMN_BUDGET = "budget";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createExpensesTable = "CREATE TABLE " + TABLE_EXPENSES + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_DESCRIPTION + " TEXT, " +
                COLUMN_AMOUNT + " REAL);";

        String createIncomesTable = "CREATE TABLE " + TABLE_INCOMES + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_SOURCE + " TEXT, " +
                COLUMN_AMOUNT + " REAL);";

        String createBudgetsTable = "CREATE TABLE " + TABLE_BUDGETS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_DESCRIPTION + " TEXT, " +
                COLUMN_AMOUNT + " REAL);";

        db.execSQL(createExpensesTable);
        Log.d("DatabaseHelper", "Creating Expenses_table...");
        db.execSQL(createIncomesTable);
        Log.d("DatabaseHelper", "Creating Incomes_table...");
        db.execSQL(createBudgetsTable);
        Log.d("DatabaseHelper", "Creating Budgets_table...");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_EXPENSES);
        Log.d("DatabaseHelper", "Updating Expenses_table...");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INCOMES);
        Log.d("DatabaseHelper", "Updating Incomes_table...");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BUDGETS);
        Log.d("DatabaseHelper", "Upgrading database from version " + oldVersion + " to " + newVersion);
        onCreate(db);
    }

    // Insert expense
    public void insertExpense(String description, double amount) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("description", description);
        values.put("amount", amount);
        db.insert("expenses", null, values);
        db.close();
        Log.d("AddEditExpense", "Expense saved: " + description + ", Amount: " + amount);
    }

    // Insert income
    public void insertIncome(String source, double amount) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_SOURCE, source);
        values.put(COLUMN_AMOUNT, amount);
        long result = db.insert(TABLE_INCOMES, null, values);
        if (result == -1) {
            Log.e("DatabaseHelper", "Failed to insert income");
        } else {
            Log.d("DatabaseHelper", "Income inserted successfully");
        }
    }

    public void insertBudget(String category, double amount) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_DESCRIPTION, category);
        values.put(COLUMN_AMOUNT, amount);
        db.insert("budgets", null, values);
    }

    // Add this method to DatabaseHelper
    public Expense getExpenseById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_EXPENSES, null, COLUMN_ID + "=?", new String[]{String.valueOf(id)}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            @SuppressLint("Range") String category = cursor.getString(cursor.getColumnIndex(COLUMN_DESCRIPTION));
            @SuppressLint("Range") double amount = cursor.getDouble(cursor.getColumnIndex(COLUMN_AMOUNT));
            cursor.close();
            return new Expense(category, amount); // Create and return an Expense object
        }

        if (cursor != null) {
            cursor.close(); // Close the cursor if it was opened
        }

        return null; // Return null if no expense was found
    }

    // Add this method to DatabaseHelper
    public Income getIncomeById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_INCOMES, null, COLUMN_ID + "=?", new String[]{String.valueOf(id)}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            @SuppressLint("Range") String source = cursor.getString(cursor.getColumnIndex(COLUMN_SOURCE));
            @SuppressLint("Range") double amount = cursor.getDouble(cursor.getColumnIndex(COLUMN_AMOUNT));
            cursor.close();
            return new Income(id, source, amount); // Create and return an Income object
        }

        if (cursor != null) {
            cursor.close(); // Close the cursor if it was opened
        }

        return null; // Return null if no income was found
    }

    // Add this method to DatabaseHelper
    public Budget getBudgetById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_BUDGETS, null, COLUMN_ID + "=?", new String[]{String.valueOf(id)}, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            @SuppressLint("Range") String category = cursor.getString(cursor.getColumnIndex(COLUMN_DESCRIPTION));
            @SuppressLint("Range") double budgetAmount = cursor.getDouble(cursor.getColumnIndex(COLUMN_BUDGET));
            cursor.close();
            return new Budget(category, budgetAmount); // Create and return a Budget object
        }

        if (cursor != null) {
            cursor.close(); // Close the cursor if it was opened
        }

        return null; // Return null if no budget was found
    }

    // Get all expenses
    public List<String> getAllExpenses() {
        List<String> expenses = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_EXPENSES, null);
        if (cursor.moveToFirst()) {
            do {
                @SuppressLint("Range") String category = cursor.getString(cursor.getColumnIndex(COLUMN_DESCRIPTION));
                @SuppressLint("Range") double amount = cursor.getDouble(cursor.getColumnIndex(COLUMN_AMOUNT));
                expenses.add("Expense: " + category + " - Amount: " + amount);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return expenses;
    }

    // Get all incomes
    public List<String> getAllIncomes() {
        List<String> incomes = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_INCOMES, null);
        if (cursor.moveToFirst()) {
            do {
                @SuppressLint("Range") String source = cursor.getString(cursor.getColumnIndex(COLUMN_SOURCE));
                @SuppressLint("Range") double amount = cursor.getDouble(cursor.getColumnIndex(COLUMN_AMOUNT));
                incomes.add("Income: " + source + " | Amount: " + amount);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return incomes;
    }

    // Get all budgets
    public List<Budget> getAllBudgets() {
        List<Budget> budgets = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT " + COLUMN_DESCRIPTION + ", " + COLUMN_AMOUNT + " FROM " + TABLE_BUDGETS, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                @SuppressLint("Range") String description = cursor.getString(cursor.getColumnIndex(COLUMN_DESCRIPTION));
                @SuppressLint("Range") double amount = cursor.getDouble(cursor.getColumnIndex(COLUMN_AMOUNT));
                budgets.add(new Budget(description, amount));
            } while (cursor.moveToNext());
            cursor.close();
        }

        return budgets;
    }

    // Update expense
    public void updateExpense(int id, String category, double amount) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_DESCRIPTION, category);
        values.put(COLUMN_AMOUNT, amount);
        db.update(TABLE_EXPENSES, values, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
    }

    // Update income
    public void updateIncome(int id, String source, double amount) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_SOURCE, source);
        values.put(COLUMN_AMOUNT, amount);
        db.update(TABLE_INCOMES, values, COLUMN_ID + "=?", new String[]{ String.valueOf(id)});
    }

    public void updateBudget(int id, String category, double amount) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("category", category);
        values.put("budget", amount);
        db.update("budgets", values, "id=?", new String[]{String.valueOf(id)});
    }

    private void WritableDatabase() {
    }

    // Delete expense
    public void deleteExpense(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_EXPENSES, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
    }

    // Delete income
    public void deleteIncome(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("incomes", "id=?", new String[]{String.valueOf(id)});
    }

    public void deleteBudget(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("budgets", "id=?", new String[]{String.valueOf(id)});
    }

    public List<String> getAllExpensesIncomesAndBudgets() {

        // Get all expenses
        List<String> expenses = getAllExpenses();
        List<String> dataList = new ArrayList<>(expenses); // Add expenses to the dataList

        // Get all incomes
        List<String> incomes = getAllIncomes();
        dataList.addAll(incomes); // Add incomes to the dataList

        return dataList; // Return the combined list
    }
}