package com.yuhjnry57.profitchpro;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextCost, editTextSellPrice;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextCost = findViewById(R.id.editTextCost);
        editTextSellPrice = findViewById(R.id.editTextSellPrice);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnCopy = findViewById(R.id.btnCopy);
        btnShare = findViewById(R.id.btnShare);
        btnReset = findViewById(R.id.btnReset);
        resultCard = findViewById(R.id.resultCard);
        textResult = findViewById(R.id.textResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Profit amount will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateProfit();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateProfit() {
        String costStr = editTextCost.getText().toString().trim();
        String sellStr = editTextSellPrice.getText().toString().trim();

        if (costStr.isEmpty() || sellStr.isEmpty()) {
            Toast.makeText(this, "Enter both cost price and sell price.", Toast.LENGTH_SHORT).show();
            return;
        }

        double costPrice = Double.parseDouble(costStr);
        double sellPrice = Double.parseDouble(sellStr);

        if (costPrice <= 0 || sellPrice <= 0) {
            resultText = "Please enter valid positive values.";
        } else if (sellPrice < costPrice) {
            double loss = costPrice - sellPrice;
            resultText = "Loss Amount: " + String.format("%.2f", loss);
        } else {
            double profit = sellPrice - costPrice;
            double profitPercent = (profit / costPrice) * 100;
            resultText = "Profit: " + String.format("%.2f", profit) + "\nProfit %: " + String.format("%.2f", profitPercent) + "%";
        }

        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("ProfitChPro Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextCost.setText("");
        editTextSellPrice.setText("");
        resultText = "";
        textResult.setText("Profit amount will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}