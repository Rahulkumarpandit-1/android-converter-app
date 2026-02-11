package com.example.myapplication;

import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
public class MainActivity extends AppCompatActivity {
    private ImageView weightlogo;
    private ImageView templogo;
    private ImageView calclogo;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        templogo=findViewById(R.id.templogo);
        templogo.setOnClickListener(v -> {
            Intent t = new Intent(MainActivity.this, TempActivity.class);
            startActivity(t);
        });
        weightlogo =findViewById(R.id.weightlogo);
        weightlogo.setOnClickListener( v ->{
            Intent w=new Intent(MainActivity.this,MainActivity1.class);
            startActivity(w);
        });
        calclogo=findViewById(R.id.calclogo);
          calclogo.setOnClickListener(v -> {
             Intent c=new Intent(MainActivity.this,calc_activity.class);
             startActivity(c);
          });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}