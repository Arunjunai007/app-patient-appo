package com.example.ex1_mob;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AppointmentActivity extends AppCompatActivity {

    EditText etPatientName, etAge, etPhone, etDisease;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect XML to Java
        etPatientName = findViewById(R.id.etPatientName);
        etAge = findViewById(R.id.etAge);
        etPhone = findViewById(R.id.etPhone);
        etDisease = findViewById(R.id.etDisease);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String name = etPatientName.getText().toString();
                String age = etAge.getText().toString();
                String phone = etPhone.getText().toString();
                String disease = etDisease.getText().toString();

                if (name.isEmpty() || age.isEmpty() || phone.isEmpty() || disease.isEmpty()) {

                    Toast.makeText(AppointmentActivity.this,
                            "Please fill all fields",
                            Toast.LENGTH_SHORT).show();

                } else {

                    // Change text color to RED
                    etPatientName.setTextColor(Color.RED);
                    etAge.setTextColor(Color.RED);
                    etPhone.setTextColor(Color.RED);
                    etDisease.setTextColor(Color.RED);

                    Toast.makeText(AppointmentActivity.this,
                            "Appointment Booked Successfully",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}