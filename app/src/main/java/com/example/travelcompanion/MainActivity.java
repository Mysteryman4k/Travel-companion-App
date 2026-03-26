package com.example.travelcompanion;

import android.os.Bundle;
import android.view.View;
import android.widget.Spinner;
import android.widget.EditText;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerSource, spinnerDest;
    private EditText editValue;
    private Button btnConvert;
    private TextView txtResult;
    private String[] units;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerSource = findViewById(R.id.spinnerSource);
        spinnerDest = findViewById(R.id.spinnerDest);
        editValue = findViewById(R.id.editValue);
        btnConvert = findViewById(R.id.btnConvert);
        txtResult = findViewById(R.id.txtResult);

        units = getResources().getStringArray(R.array.units);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                units
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        spinnerSource.setAdapter(adapter);
        spinnerDest.setAdapter(adapter);

        spinnerSource.setSelection(0);
        spinnerDest.setSelection(1);

        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performConversion();
            }
        });
    }

    private void performConversion() {
        String inputStr = editValue.getText().toString().trim();

        if (inputStr.isEmpty()) {
            Toast.makeText(this, "Please enter a value", Toast.LENGTH_SHORT).show();
            return;
        }

        double inputValue;
        try {
            inputValue = Double.parseDouble(inputStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter a valid number", Toast.LENGTH_SHORT).show();
            return;
        }

        String source = units[spinnerSource.getSelectedItemPosition()];
        String destination = units[spinnerDest.getSelectedItemPosition()];

        double result = convert(source, destination, inputValue);

        txtResult.setText(String.format("Result: %.4f %s", result, destination));
    }

    private double convert(String source, String dest, double value) {

        if (source.equals(dest)) {
            Toast.makeText(this, "Same unit selected - returning original value", Toast.LENGTH_SHORT).show();
            return value;
        }

        // Currencies
        if (source.equals("USD") && dest.equals("AUD")) return value * 1.55;
        if (source.equals("USD") && dest.equals("EUR")) return value * 0.92;
        if (source.equals("USD") && dest.equals("JPY")) return value * 148.50;
        if (source.equals("USD") && dest.equals("GBP")) return value * 0.78;

        if (source.equals("AUD") && dest.equals("USD")) return value / 1.55;
        if (source.equals("EUR") && dest.equals("USD")) return value / 0.92;
        if (source.equals("JPY") && dest.equals("USD")) return value / 148.50;
        if (source.equals("GBP") && dest.equals("USD")) return value / 0.78;

        // Fuel Efficiency
        if (source.equals("MPG") && dest.equals("KM/L")) return value * 0.425;
        if (source.equals("KM/L") && dest.equals("MPG")) return value / 0.425;

        // Temperature
        if (source.equals("Celsius") && dest.equals("Fahrenheit")) return value * 1.8 + 32;
        if (source.equals("Fahrenheit") && dest.equals("Celsius")) return (value - 32) / 1.8;
        if (source.equals("Celsius") && dest.equals("Kelvin")) return value + 273.15;
        if (source.equals("Kelvin") && dest.equals("Celsius")) return value - 273.15;

        Toast.makeText(this, "Conversion not supported between " + source + " and " + dest, Toast.LENGTH_LONG).show();
        return value;
    }
}