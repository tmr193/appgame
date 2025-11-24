package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ScoreActivity extends AppCompatActivity {
    private TextView score, numG,displayn;
    String name2;
    private Button backbtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent=getIntent();
        name2= intent.getStringExtra("Name");
        setContentView(R.layout.activity_score);
        displayn=findViewById(R.id.Tv4);
        int countall= MainActivity.countall;
        score = findViewById(R.id.Tv3);
        numG= findViewById(R.id.Tv2);
        backbtn = findViewById(R.id.btnback);
        displayn.setText(name2);
        score.setText("Total wins:"+countall);
        numG.setText("games played:"+MainActivity.totalgames);
        Intent mainAc = new Intent(ScoreActivity.this,MainActivity.class);
        backbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(mainAc);
                finish();
                System.exit(0);
            }
        });
    }

}