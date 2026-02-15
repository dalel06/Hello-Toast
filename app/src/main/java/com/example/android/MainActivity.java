package com.example.android;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            mShowCount = findViewById(R.id.show_count);
            return insets;

        });
    }


    private int mCount = 0;
    private TextView mShowCount;


    public void showToast(View view) {
        Toast.makeText(this, R.string.app_name, Toast.LENGTH_SHORT).show();
    }

    public void countUp(View view) {
            mCount++;
            mShowCount.setText(Integer.toString(mCount));
        }
    }







