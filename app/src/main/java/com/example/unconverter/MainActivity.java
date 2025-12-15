package com.example.unconverter;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText inputValue;
    Spinner unitSpinner;
    Button convertBtn;
    TextView resultText;

    String[] units = {
            "Meters to Kilometers",
            "Kilometers to Meters",
            "Meters to Miles",
            "Miles to Meters"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI components
        inputValue = findViewById(R.id.inputValue);
        unitSpinner = findViewById(R.id.unitSpinner);
        convertBtn = findViewById(R.id.convertBtn);
        resultText = findViewById(R.id.resultText);

        // Spinner Adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                units
        );
        unitSpinner.setAdapter(adapter);

        // Convert Button Click
        convertBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (inputValue.getText().toString().isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Please enter a value",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                double value = Double.parseDouble(inputValue.getText().toString());
                double result = 0;

                switch (unitSpinner.getSelectedItemPosition()) {
                    case 0:
                        result = value / 1000; // meters → km
                        break;
                    case 1:
                        result = value * 1000; // km → meters
                        break;
                    case 2:
                        result = value * 0.000621371; // meters → miles
                        break;
                    case 3:
                        result = value / 0.000621371; // miles → meters
                        break;
                }

                resultText.setText("Result: " + result);
            }
        });
    }
}
