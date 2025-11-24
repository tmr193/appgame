package com.example.myapplication;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

    public class MainActivity extends AppCompatActivity {
        private TextView a, b, c, d, e, f, tv0, tv0of6;
        private Button btnnew, btnstart, score,exit3;
        private int at, bt, ct, dt, et, ft, x, count = 0;
        private boolean isStart = false;
        public static int countall, totalgames;
        private Handler handler;
        private Runnable runnable;
        private AlertDialog dialog;
        private EditText nameu2;
        private String name ;



        private void initViews() {
            a = findViewById(R.id.Tv1);
            b = findViewById(R.id.Tv2);
            c = findViewById(R.id.Tv3);
            d = findViewById(R.id.Tv4);
            exit3=findViewById(R.id.btnExit);
            e = findViewById(R.id.Tv5);
            f = findViewById(R.id.Tv6);
            nameu2=findViewById(R.id.ed);
            tv0 = findViewById(R.id.tv0);
            tv0of6 = findViewById(R.id.tv0of6);
            btnnew = findViewById(R.id.btnnew);
            btnstart = findViewById(R.id.btnstart);
            score = findViewById(R.id.btnscore);
            name = nameu2.getText().toString();

        }

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);
            initViews();
            initRndNum();
            handler = new Handler(Looper.getMainLooper());

            runnable = new Runnable() {
                @Override
                public void run() {
                    x = (int) (Math.random() * 39) + 1;
                    tv0.setText(String.valueOf(x));
                    handler.postDelayed(runnable, 1000);
                }
            };

            a.setText(String.valueOf(at));
            b.setText(String.valueOf(bt));
            c.setText(String.valueOf(ct));
            d.setText(String.valueOf(dt));
            e.setText(String.valueOf(et));
            f.setText(String.valueOf(ft));
            Intent scoreAc = new Intent(MainActivity.this, ScoreActivity.class);

            btnstart.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    // Start delay
                    isStart = !isStart;


                    if (isStart) {
                        btnstart.setText("Stop");
                        btnstart.setBackgroundColor(Color.RED);
                        handler.postDelayed(runnable, 1000);
                    } else {
                        btnstart.setText("Start");
                        btnstart.setBackgroundColor(Color.GREEN);
                        handler.removeCallbacks(runnable);
                        if (x == at) {
                            a.setBackgroundColor(Color.RED);
                            count++;
                            tv0of6.setText(count + " of 6");
                        }
                        if (x == bt) {
                            b.setBackgroundColor(Color.RED);
                            count++;
                            tv0of6.setText(count + " of 6");

                        }
                        if (x == ct) {
                            c.setBackgroundColor(Color.RED);
                            count++;
                            tv0of6.setText(count + " of 6");
                        }
                        if (x == dt) {
                            d.setBackgroundColor(Color.RED);
                            count++;
                            tv0of6.setText(count + " of 6");
                        }
                        if (x == et) {
                            e.setBackgroundColor(Color.RED);
                            count++;
                            tv0of6.setText(count + " of 6");
                        }
                        if (x == ft) {
                            f.setBackgroundColor(Color.RED);
                            count++;
                            tv0of6.setText(count + " of 6");
                        }
                        if (runnable != null) {
                            handler.removeCallbacks(runnable);
                        }
                    }
                }
            });
            btnnew.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    at = (int) (Math.random() * 39) + 1;
                    bt = (int) (Math.random() * 39) + 1;
                    ct = (int) (Math.random() * 39) + 1;
                    dt = (int) (Math.random() * 39) + 1;
                    et = (int) (Math.random() * 39) + 1;
                    ft = (int) (Math.random() * 39) + 1;

                    a.setText(String.valueOf(at));
                    b.setText(String.valueOf(bt));
                    c.setText(String.valueOf(ct));
                    d.setText(String.valueOf(dt));
                    e.setText(String.valueOf(et));
                    f.setText(String.valueOf(ft));

                    a.setBackgroundColor(Color.WHITE);
                    b.setBackgroundColor(Color.WHITE);
                    c.setBackgroundColor(Color.WHITE);
                    d.setBackgroundColor(Color.WHITE);
                    e.setBackgroundColor(Color.WHITE);
                    f.setBackgroundColor(Color.WHITE);
                    isStart = false;
                    countall += count;
                    count = 0;
                    totalgames++;
                    tv0of6.setText(count + " of 6");
                    btnstart.setText("Start");
                }
            });
            exit3.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                   initDialog();
                }
            });

            score.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    scoreAc.putExtra("Name",name);
                    startActivity(scoreAc);
                    finish();
                }
            });
            ;
        }

        private void initRndNum() {
            at = (int) (Math.random() * 39) + 1;
            bt = (int) (Math.random() * 39) + 1;
            ct = (int) (Math.random() * 39) + 1;
            et = (int) (Math.random() * 39) + 1;
            ft = (int) (Math.random() * 39) + 1;
            dt = (int) (Math.random() * 39) + 1;
        }
        public void initDialog(){
            AlertDialog.Builder alertDialog= new AlertDialog.Builder(this);
            alertDialog.setTitle("Exit");
            alertDialog.setMessage("Are you sure?");
            alertDialog.setIcon(R.drawable.ic_launcher_background);
            alertDialog.setCancelable(false);
            alertDialog.setPositiveButton("yes", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialogInterface, int i) {
                    finish();
                    System.exit(0);
                }
            });
            alertDialog.setNegativeButton("no", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            alertDialog.show();
        }

        }

