package com.example.myapplication;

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

import com.google.android.material.appbar.MaterialToolbar;

public class MainActivity1 extends AppCompatActivity {
 private Button button;
 private TextView textView3;
private EditText editText;
private Spinner fromspinner;
private Spinner tospinner;
private MaterialToolbar toolbar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main1);
        MaterialToolbar toolbar = findViewById(R.id.topAppBar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Unit converter");
        toolbar.setNavigationOnClickListener(v -> finish());

        button = findViewById(R.id.button);
        textView3 = findViewById(R.id.textView3);
        editText = findViewById(R.id.editText);
        fromspinner=findViewById(R.id.fromspinner);
        tospinner=findViewById(R.id.tospinner);
        String[] units={"Kilogram","Gram","Pound","Tonne"};
         ArrayAdapter<String> adapter=new ArrayAdapter<>(
                 this,
                 android.R.layout.simple_spinner_item,units
         );

         adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
         fromspinner.setAdapter(adapter);
         tospinner.setAdapter(adapter);

         button.setOnClickListener(new View.OnClickListener() {
             @Override
             public void onClick(View view) {
                 String inputText= editText.getText().toString();

                 if(inputText.isEmpty()){
                     Toast.makeText(MainActivity1.this,"Please enter a value", Toast.LENGTH_SHORT).show();
                     return;
                 }
                 double inputvalue=Double.parseDouble(inputText);
                 String fromUnit=fromspinner.getSelectedItem().toString();
                 String tounit  =tospinner.getSelectedItem().toString();

                 double result=0;
                 double valueInkg=0;

                 if(fromUnit.equals("Kilogram")) valueInkg=inputvalue;
                 else if(fromUnit.equals("Gram")) valueInkg=inputvalue/1000;
                 else if(fromUnit.equals("Pound")) valueInkg=inputvalue*0.453592;
                 else if(fromUnit.equals("Tonne")) valueInkg=inputvalue*1000;

                 if(tounit.equals("Kilogram")) result=valueInkg;
                 if(tounit.equals("Gram")) result=valueInkg*1000;
                 if(tounit.equals("Pound")) result=valueInkg/0.453592;
                 if(tounit.equals("Tonne")) result=valueInkg/1000;

                 textView3.setText("Result:"+result);
             }
         });
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }
    }
