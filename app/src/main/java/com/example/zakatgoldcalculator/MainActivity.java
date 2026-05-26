package com.example.zakatgoldcalculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editWeight, editValue;
    Spinner spinnerType;
    Button btnCalculate, btnReset, btnAbout;
    TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editWeight = findViewById(R.id.editWeight);
        editValue = findViewById(R.id.editValue);
        spinnerType = findViewById(R.id.spinnerType);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnReset = findViewById(R.id.btnReset);
        btnAbout = findViewById(R.id.btnAbout);
        textResult = findViewById(R.id.textResult);

        String[] goldTypes = {"Keep", "Wear"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                goldTypes
        );

        spinnerType.setAdapter(adapter);

        btnCalculate.setOnClickListener(v -> {

            String weightStr = editWeight.getText().toString();
            String valueStr = editValue.getText().toString();

            if(weightStr.isEmpty()){

                editWeight.setError("Please enter gold weight");
                editWeight.requestFocus();
                return;

            }

            if(valueStr.isEmpty()){

                editValue.setError("Please enter gold value");
                editValue.requestFocus();
                return;

            }

            double weight = Double.parseDouble(weightStr);
            double value = Double.parseDouble(valueStr);

            String type = spinnerType.getSelectedItem().toString();

            int uruf;

            if(type.equals("Keep")){

                uruf = 85;

            } else {

                uruf = 200;

            }

            double totalGoldValue = weight * value;

            double goldMinusUruf = weight - uruf;

            if(goldMinusUruf < 0){

                goldMinusUruf = 0;

            }

            double zakatPayableValue = goldMinusUruf * value;

            double totalZakat = zakatPayableValue * 0.025;

            textResult.setText(
                    "Total Gold Value: RM " + totalGoldValue +
                            "\nGold Value that is Zakat Payable: RM "
                            + zakatPayableValue +
                            "\nGold Weight Minus Uruf: "
                            + goldMinusUruf + " gram" +
                            "\nTotal Zakat: RM "
                            + totalZakat
            );

        });

        btnReset.setOnClickListener(v -> {

            editWeight.setText("");
            editValue.setText("");
            spinnerType.setSelection(0);
            textResult.setText("Result will appear here");

        });

        btnAbout.setOnClickListener(v -> {

            Intent intent = new Intent(
                    MainActivity.this,
                    AboutActivity.class
            );

            startActivity(intent);

        });

    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;

    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if(item.getItemId() == R.id.menuAbout){

            Intent intent = new Intent(
                    MainActivity.this,
                    AboutActivity.class
            );

            startActivity(intent);

        }

        else if(item.getItemId() == R.id.menuShare){

            Intent shareIntent = new Intent(Intent.ACTION_SEND);

            shareIntent.setType("text/plain");

            shareIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    "https://github.com/yourusername/ZakatGoldCalculator"
            );

            startActivity(
                    Intent.createChooser(
                            shareIntent,
                            "Share App"
                    )
            );

        }

        return true;

    }
}