package com.example.electrokart;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.electrokartapp.R;

public class MainActivity extends AppCompatActivity {

    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Next screen open karega (abhi HomeActivity baad me banayenge)
                Intent intent = new Intent(MainActivity.this, com.example.electrokartapp.HomeActivity.class);

                startActivity(intent);
            }
        });
    }
}
