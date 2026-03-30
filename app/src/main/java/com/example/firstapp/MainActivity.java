package com.example.firstapp;

import static com.example.firstapp.R.*;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText editname;
    private Button btnshow;
    private Spinner spn;
    private TextView txtRes;
    private Object PLDataAccess;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setupViews();
       // bindspinner();

        btnshow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String msg = "";
                String name = editname.getText().toString();
                if (!name.isEmpty()) {
                    msg = "Welcome " + name;
                    String pl = spn.getSelectedItem().toString();
                    msg+= ", " + pl;
                } else {
                    msg = " enter your name ";
                }

               txtRes.setText(msg);
            }
        });
    }

//    private void bindspinner() {
//
//        String[] arr = PLDataAccess.getPls();
//        ArrayAdapter<String> adapter = new ArrayAdapter<>(MainActivity.this,
//                android.R.layout.simple_spinner_item, arr);
//        spn.setAdapter(adapter);
//    }

    private void setupViews() {
        //start code
        editname = findViewById(R.id.editname);
        btnshow = findViewById(R.id.btnshow);
        spn = findViewById(R.id.spntf);
        txtRes = findViewById(id.txtfl);
    }
}