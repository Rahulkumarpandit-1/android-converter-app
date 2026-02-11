package com.example.myapplication;


import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.card.MaterialCardView;
import net.objecthunter.exp4j.ExpressionBuilder;

public class calc_activity extends AppCompatActivity implements View.OnClickListener {
    TextView inputview, resultview;
    public  MaterialCardView resultCardView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calc);
        inputview = findViewById(R.id.inputview);
        resultview = findViewById(R.id.resultview);
        resultCardView = findViewById(R.id.result_card_view);
        ImageView backarrow = findViewById(R.id.backarrow);

        assignID(R.id.buttonc);
        assignID(R.id.buttonac);
        assignID(R.id.buttonper);
        assignID(R.id.buttondiv);
        assignID(R.id.button7);
        assignID(R.id.button8);
        assignID(R.id.button9);
        assignID(R.id.buttonmul);
        assignID(R.id.button4);
        assignID(R.id.button5);
        assignID(R.id.button6);
        assignID(R.id.buttonmin);
        assignID(R.id.button1);
        assignID(R.id.button2);
        assignID(R.id.button3);
        assignID(R.id.buttonplus);
        assignID(R.id.button0);
        assignID(R.id.buttondot);
        assignID(R.id.buttonequal);



        backarrow.setOnClickListener(v -> finish());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    void assignID(int id) {
        findViewById(id).setOnClickListener(this);
    }


    @Override
    public void onClick(View v) {
        AppCompatButton button = (AppCompatButton) v;
        String buttonText = button.getText().toString();
        String dataToCalculate = inputview.getText().toString();

        switch (buttonText) {
            case "AC":
                inputview.setText("");
                resultview.setText("0");
                return;
            case "C":
                if (!dataToCalculate.isEmpty()) {
                    dataToCalculate = dataToCalculate.substring(0, dataToCalculate.length() - 1);
                }
                inputview.setText(dataToCalculate);
                return;
            case "=":
                String finalResult = getResult(dataToCalculate);
                resultview.setText(finalResult);
                if (!finalResult.equals("Err")) {
                    inputview.setText(dataToCalculate);
                }
                return;
            default:
                dataToCalculate = dataToCalculate + buttonText;
                inputview.setText(dataToCalculate);
        }
    }

    String getResult(String data) {
        try {
            data = data.replaceAll("x", "*");
            double result = new ExpressionBuilder(data).build().evaluate();
            if (result == (long) result) {
                return String.format("%d", (long) result);
            } else {
                return String.format("%s", result);
            }
        } catch (Exception e) {
            return "Err";
        }
    }
}
