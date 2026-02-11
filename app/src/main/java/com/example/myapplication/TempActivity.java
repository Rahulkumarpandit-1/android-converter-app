package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
public class TempActivity extends AppCompatActivity {
    private ImageView backarrow;
    private RadioGroup Radiogr1;
    private RadioGroup Radiogr2;
    private Button button2;
    private EditText inputview;
    private TextView resultview;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_temp);
        resultview=findViewById(R.id.resultview);
        inputview=findViewById(R.id.inputview);
        Radiogr1=findViewById(R.id.Radiogr1);
        Radiogr2=findViewById(R.id.Radiogr2);
        backarrow=findViewById(R.id.backarrow);
        button2=findViewById(R.id.button2);
        backarrow.setOnClickListener(v ->finish());
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String value = inputview.getText().toString();
                int fromgroup = Radiogr1.getCheckedRadioButtonId();
                int toGroup = Radiogr2.getCheckedRadioButtonId();
                if (value.isEmpty()) {
                    Toast.makeText(TempActivity.this, " Please Input some value", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (fromgroup == -1 || toGroup == -1) {
                    Toast.makeText(TempActivity.this, "Please select unit", Toast.LENGTH_SHORT).show();
                    return;
                }
                RadioButton frombtn = findViewById(fromgroup);
                RadioButton tobtn = findViewById(toGroup);

                String fromunit = frombtn.getText().toString();
                String tounit = tobtn.getText().toString();
                double inpvalue=Double.parseDouble(value);
                double result=0;
                double celvalue=0;

                if(fromunit.equals("Celsius") ) celvalue=inpvalue;
                else if(fromunit.equals("Fahrenheit")) celvalue=(inpvalue-32)*5.0/9;
                else if(fromunit.equals("Kelvin"))  celvalue=inpvalue-273.15;

                if(tounit.equals("Celsius")) result=celvalue;
                else if(tounit.equals("Fahrenheit")) result=(celvalue*9.0/5)+32;
                else if(tounit.equals("Kelvin")) result=celvalue+273.15;

                resultview.setText("Result is: "+result);
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}