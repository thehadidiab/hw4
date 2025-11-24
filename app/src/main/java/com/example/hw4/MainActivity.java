package com.example.hw4;

import android.app.Dialog;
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
    private TextView n1,n2,n3,n4,n5,n6,change,score;
    private String fn="",age1="";
    EditText insName,insAge;
    private TextView nameandage;
    private boolean b1=false,b2=false,b3=false,b4=false,b5=false,b6=false;
    private Button st, ng, ScoreButton,exit,y,n,in;
    boolean start=false;
    private int right =0,attempts =0;
    public static int allRight=0,games=0;
    private Runnable ngr;
    Handler handler;
    int num[],vc;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initVals();
        create3();
        nameandage.setText(fn+" "+age1);
        num = new int[6];
        for (int i = 0; i < 6; i++) {
            num[i] = (int) (Math.random() * (39) + 1);
        }

        Intent scoreAC =new Intent(this,ScoreActivity.class);
        n1.setText(String.valueOf(num[0]));
        n2.setText(String.valueOf(num[1]));
        n3.setText(String.valueOf(num[2]));
        n4.setText(String.valueOf(num[3]));
        n5.setText(String.valueOf(num[4]));
        n6.setText(String.valueOf(num[5]));
        handler = new Handler(Looper.getMainLooper());
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                // Code that runs after delay
                vc=(int)(Math.random()*39) + 1;
                change.setText(String.valueOf(vc));
            }
        };
        st.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                start = !start;
                if (start&&attempts<6) {
                    st.setText("Stop");
                    st.setBackgroundColor(0xFFFF0000);
                    attempts++;
                    ngr = new Runnable(){
                        @Override
                        public void run(){
                            vc=(int)(Math.random()*39) + 1;
                            change.setText(String.valueOf(vc));

                    handler.postDelayed(this, 100);}};
                    handler.post(ngr);
                }
                else{
                    // Stop the timer (cancel)
                    st.setText("Start");
                    st.setBackgroundColor( Color.GREEN );
                    start = true;
                    if(num[0]==vc &&!b1){
                        right++;
                        score.setText(right+ " out of 6");
                        b1 = true;
                        n1.setBackgroundColor(Color.GREEN);
                        allRight++;
                    }
                    if(vc==num[1]&&!b2){
                        right++;
                        score.setText(right+ " out of 6");
                        b2 = true;
                        n2.setBackgroundColor(Color.GREEN);
                        allRight++;
                    }
                    if(num[2]==vc&&!b3){
                        right++;
                        score.setText(right+ " out of 6");
                        b3 = true;
                        n3.setBackgroundColor(Color.GREEN);
                        allRight++;
                    }
                    if(num[3]==vc&&!b4){
                        right++;
                        score.setText(right+ " out of 6");
                        b4 = true;
                        n4.setBackgroundColor(Color.GREEN);
                        allRight++;
                    }
                    if(num[4]==vc&&!b5){
                        right++;
                        score.setText(right+ " out of 6");
                        b5 = true;
                        n5.setBackgroundColor(Color.GREEN);
                        allRight++;
                    }
                    if(num[5]==vc&&!b6){
                        right++;
                        score.setText(right+ " out of 6");
                        b6 = true;
                        n6.setBackgroundColor(Color.GREEN);
                        allRight++;
                    }
                    if(ngr!=null){
                        handler.removeCallbacks(ngr);
                    }
                    start=!start;
                }
            }
        });
        exit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                create2();

            }
        });
        ng.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if(attempts==6){
                    for (int i = 0; i < 6; i++) {
                        num[i]=(int) (Math.random() * (39 ) +1);
                    }
                    games++;
                    n1.setText(String.valueOf(num[0]));
                    n2.setText(String.valueOf(num[1]));
                    n3.setText(String.valueOf(num[2]));
                    n4.setText(String.valueOf(num[3]));
                    n5.setText(String.valueOf(num[4]));
                    n6.setText(String.valueOf(num[5]));
                    n1.setBackgroundColor(Color.RED);
                    n2.setBackgroundColor(Color.RED);
                    n3.setBackgroundColor(Color.RED);
                    n4.setBackgroundColor(Color.RED);
                    n5.setBackgroundColor(Color.RED);
                    n6.setBackgroundColor(Color.RED);
                    score.setText("0 out of 6");
                    start = !start;
                    right=0;
                    attempts=0;
                    b1=false;
                    b2=false;
                    b3=false;
                    b4=false;
                    b5=false;
                    b6=false;
                }
            }
        });
        ScoreButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(games>=1){

                    scoreAC.putExtra("NAME",fn);
                    startActivity(scoreAC);
            }}
        });
    }
    public void create(){
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(this);
        alertDialog.setTitle("EXIT");
        alertDialog.setMessage("PLS DON'T LEAVE");
        alertDialog.setCancelable(false);
        alertDialog.setIcon(R.drawable.img);
        alertDialog.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int i) {
                finish();
                System.exit(0);
                dialog.dismiss();
            }
        });
        alertDialog.setNegativeButton("No",new DialogInterface.OnClickListener(){
            @Override
            public void onClick(DialogInterface dialog, int i) {
                dialog.dismiss();
            }
        });
        AlertDialog dialog = alertDialog.create();
        dialog.show();
    }
    private void create2(){
        Dialog d = new Dialog(MainActivity.this);
        d.setContentView(R.layout.my_dialog);
        y=d.findViewById(R.id.pos);
        n=d.findViewById(R.id.neg);
        y.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
                System.exit(0);
            }
        });
        n.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                d.dismiss();
            }
        });
        d.show();
    }
    private void create3(){
        Dialog d = new Dialog(MainActivity.this);
        d.setContentView(R.layout.start_dialog);
        insAge=d.findViewById(R.id.ageINS);
        insName=d.findViewById(R.id.nameINS);
        in = d.findViewById(R.id.in);
        in.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(!(insName.getText().toString().isEmpty())&&!(insAge.getText().toString().isEmpty())){
                    age1=insAge.getText().toString();
                    fn=insName.getText().toString();
                    nameandage.setText(fn+" "+age1);
                    d.dismiss();
                }
            }
        });

        d.show();
    }
    private void initVals() {
        ScoreButton=findViewById(R.id.btnScore);
        n1 = findViewById(R.id.n1);
        n2 = findViewById(R.id.n2);
        n3 = findViewById(R.id.n3);
        n4 = findViewById(R.id.n4);
        n5 = findViewById(R.id.n5);
        n6 = findViewById(R.id.n6);
        st = findViewById(R.id.b);
        exit = findViewById(R.id.exit);
        change = findViewById(R.id.n);
        score = findViewById(R.id.score);
        ng = findViewById(R.id.ng);
        y=findViewById(R.id.pos);
        n=findViewById(R.id.neg);
        nameandage=findViewById(R.id.tvnaa);

    }
}