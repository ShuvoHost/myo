package com.example.myapps;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class IncreementActivity extends AppCompatActivity {

    private  int foodAlawonc = 1500;
    private  int carRent = 730;
    private  int medical = 1000;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_increement);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        TextView  totalIncreement = findViewById(R.id.yerlyTotalIncreement);
        TextView  basicIncreement = findViewById(R.id.basicIncreenentTV);
        TextView  newOvertimeRateHour = findViewById(R.id.newOTRateTV);
        TextView  overtimeRateIncreement = findViewById(R.id.increementOTTV);
        TextView  newGrose = findViewById(R.id.newGroseTV);

        EditText  PastGrosSalary = findViewById(R.id.pastGroseSalary);
        EditText  increementPersent = findViewById(R.id.increementPersent);
        Button incBtn = findViewById(R.id.increementBtn);


        //increement method
        incBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                String getpastGrose = PastGrosSalary.getText().toString().trim();
                String getincPersent = increementPersent.getText().toString().trim();

                int pastGroseSalary = Integer.parseInt(getpastGrose);
                int incPersent = Integer.parseInt(getincPersent);

                double fixedAllowance = foodAlawonc + carRent + medical;


                double getBasic = (pastGroseSalary - fixedAllowance) / 1.5;


                double getIncreement = getBasic * incPersent / 100;
                double houseREnt = getIncreement / 2;

                double totalIncreementTaka = getIncreement + houseREnt;
                //Set Value
                totalIncreement.setText(String.valueOf(totalIncreementTaka));


                double newBasic = getBasic + getIncreement;
               basicIncreement.setText(String.valueOf(newBasic));


                double getOTRate = (newBasic / 208) *2;
                newOvertimeRateHour.setText(String.valueOf(getOTRate));



               double getNewGrose = pastGroseSalary + totalIncreementTaka;
                newGrose.setText(String.valueOf(getNewGrose));


            }
        });


    }
}