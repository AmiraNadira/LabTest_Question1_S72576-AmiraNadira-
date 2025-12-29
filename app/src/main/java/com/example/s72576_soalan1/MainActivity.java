package com.example.s72576_soalan1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etBillAmount = findViewById(R.id.etBillAmount);
        RadioGroup rgTipPercentage = findViewById(R.id.rgTipPercentage);
        Button btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(v -> {
            String amountStr = etBillAmount.getText().toString();
            if (amountStr.isEmpty()) {
                etBillAmount.setError("Required");
                return;
            }

            double billAmount = Double.parseDouble(amountStr);
            if (billAmount <= 0) {
                etBillAmount.setError("Must be > 0");
                return;
            }

            int selectedId = rgTipPercentage.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "Select Tip %", Toast.LENGTH_SHORT).show();
                return;
            }

            double percent = 0;
            if (selectedId == R.id.rb5) percent = 5;
            else if (selectedId == R.id.rb10) percent = 10;
            else if (selectedId == R.id.rb15) percent = 15;

            double tip = billAmount * (percent / 100);
            Toast.makeText(this, String.format("Tip Amount: RM%.2f", tip), Toast.LENGTH_SHORT).show();
        });
    }
}
