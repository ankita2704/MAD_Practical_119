package com.example.input_controls;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etName, etEmail;
    RadioGroup radioGroup;
    CheckBox cbJava, cbAndroid;
    Spinner spinnerCity;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        radioGroup = findViewById(R.id.radioGroup);
        cbJava = findViewById(R.id.cbJava);
        cbAndroid = findViewById(R.id.cbAndroid);
        spinnerCity = findViewById(R.id.spinnerCity);
        btnSubmit = findViewById(R.id.btnSubmit);

        // Spinner data
        String[] cities = {"Select City", "Pune", "Mumbai", "Delhi"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, cities);
        spinnerCity.setAdapter(adapter);

        btnSubmit.setOnClickListener(v -> {

            String name = etName.getText().toString();
            String email = etEmail.getText().toString();

            int selectedId = radioGroup.getCheckedRadioButtonId();
            RadioButton rb = findViewById(selectedId);
            String gender = (rb != null) ? rb.getText().toString() : "Not selected";

            String skills = "";
            if (cbJava.isChecked()) skills += "Java ";
            if (cbAndroid.isChecked()) skills += "Android";

            String city = spinnerCity.getSelectedItem().toString();

            Toast.makeText(this,
                    name + "\n" + email + "\n" + gender + "\n" + skills + "\n" + city,
                    Toast.LENGTH_LONG).show();
        });
    }
}