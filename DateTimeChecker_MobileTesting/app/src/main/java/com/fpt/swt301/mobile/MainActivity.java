package com.fpt.swt301.mobile;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Thin Android UI wrapper around DateTimeChecker.
 * Inputs: day / month / year. Button: Check. Output: result text.
 * View ids are stable so Espresso can drive them.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final EditText edtDay = findViewById(R.id.edtDay);
        final EditText edtMonth = findViewById(R.id.edtMonth);
        final EditText edtYear = findViewById(R.id.edtYear);
        final Button btnCheck = findViewById(R.id.btnCheck);
        final TextView txtResult = findViewById(R.id.txtResult);

        btnCheck.setOnClickListener(v -> {
            String result;
            try {
                int day = Integer.parseInt(edtDay.getText().toString().trim());
                int month = Integer.parseInt(edtMonth.getText().toString().trim());
                int year = Integer.parseInt(edtYear.getText().toString().trim());

                boolean valid = DateTimeChecker.isValidDate(day, month, year);
                result = valid ? "VALID" : "INVALID";
            } catch (NumberFormatException e) {
                result = "INVALID";
            }
            txtResult.setText(result);
        });
    }
}
