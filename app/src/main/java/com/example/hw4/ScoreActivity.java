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
        private Button back;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_score);
        s=findViewById(R.id.s);
        general=findViewById(R.id.general);
        g=findViewById(R.id.g);
        s.setText("Total points:"+MainActivity.allRight);
        g.setText("Games played:"+MainActivity.games);
        Intent mainAC =new Intent(ScoreActivity.this,MainActivity.class);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                    startActivity(mainAC);
                }
        });
    }
}