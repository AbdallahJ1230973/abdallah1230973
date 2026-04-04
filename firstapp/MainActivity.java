package com.example.firstapp;

import static com.example.firstapp.R.*;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.firstapp.dataaccess.PLDataaccess;

public class MainActivity extends AppCompatActivity {

    private EditText editname;
    private Button btnshow;
    private Spinner spn;
    private CheckBox rembtn;
    private Switch agreebtn;
    private RadioButton malebtn;
    private RadioButton femalebtn;
    private RadioGroup rdlayout;
    private TextView txtRes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setupViews();
        bindspinner();

        btnshow.setOnClickListener(v -> {
            String name = editname.getText().toString().trim();

            if (name.isEmpty()) {
                txtRes.setText("Enter your name");
                return;
            }

            if (!agreebtn.isChecked()) {
                txtRes.setText("You must accept terms first");
                return;
            }

            String msg = "Welcome " + name;

            String pl = spn.getSelectedItem().toString();
            msg += ", " + pl;

            int selectedId = rdlayout.getCheckedRadioButtonId();
            if (selectedId == R.id.malerd) {
                msg += ", Male";
            } else if (selectedId == R.id.femalerd) {
                msg += ", Female";
            } else {
                msg += ", No gender selected";
            }

            if (rembtn.isChecked()) {
                msg += ", Remembered";
            }

            msg += ", Terms Accepted";

            txtRes.setText(msg);
        });
    }

    private void bindspinner() {
        String[] arr = PLDataaccess.getPls();
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                arr
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spn.setAdapter(adapter);
    }

    private void setupViews() {
        editname = findViewById(R.id.editname);
        btnshow = findViewById(R.id.savebtn);
        spn = findViewById(R.id.spntf);
        rembtn = findViewById(R.id.rememberCB);
        agreebtn = findViewById(R.id.termsswtch);
        malebtn = findViewById(R.id.malerd);
        femalebtn = findViewById(R.id.femalerd);
        rdlayout = findViewById(R.id.radiogroup);
        txtRes = findViewById(R.id.txtRes);
    }
}