package com.example.hw4;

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
        private TextView s,general,g;
        private String name;
        private Button back;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent =getIntent();
        name =intent.getStringExtra("NAME");;
        setContentView(R.layout.activity_score);
        s=findViewById(R.id.s);
        back=findViewById(R.id.back);
        general=findViewById(R.id.general);
        g=findViewById(R.id.g);
        s.setText(name+" Total points:"+MainActivity.allRight);
        g.setText("Games played:"+MainActivity.games);
        Intent mainAC =new Intent(this,MainActivity.class);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                    startActivity(mainAC);
                }
        });
    }
}