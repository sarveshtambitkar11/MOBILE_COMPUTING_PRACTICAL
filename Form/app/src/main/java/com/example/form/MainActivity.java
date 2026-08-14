package com.example.form;

import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.example.form.R;

public class MainActivity extends AppCompatActivity {

    EditText edtName, edtEmail, edtMobile;
    RadioGroup radioGender;
    CheckBox checkAndroid, checkJava;
    Spinner spinnerCourse;
    Button btnRegister;
    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Connect XML components with Java
        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtMobile = findViewById(R.id.edtMobile);

        radioGender = findViewById(R.id.radioGender);

        checkAndroid = findViewById(R.id.checkAndroid);
        checkJava = findViewById(R.id.checkJava);

        spinnerCourse = findViewById(R.id.spinnerCourse);

        btnRegister = findViewById(R.id.btnRegister);
        txtResult = findViewById(R.id.txtResult);


        // Spinner data
        String[] courses = {
                "Select Course",
                "MCA",
                "MBA",
                "BCA",
                "BBA"
        };

        // Create Adapter
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        courses
                );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        // Attach Adapter
        spinnerCourse.setAdapter(adapter);


        // Register button click
        btnRegister.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                // Get name, email and mobile
                String name =
                        edtName.getText().toString().trim();

                String email =
                        edtEmail.getText().toString().trim();

                String mobile =
                        edtMobile.getText().toString().trim();


                // Validation
                if (name.isEmpty()) {
                    edtName.setError("Enter Student Name");
                    edtName.requestFocus();
                    return;
                }

                if (email.isEmpty()) {
                    edtEmail.setError("Enter Email");
                    edtEmail.requestFocus();
                    return;
                }

                if (mobile.isEmpty()) {
                    edtMobile.setError("Enter Mobile Number");
                    edtMobile.requestFocus();
                    return;
                }


                // Get selected gender
                int selectedId =
                        radioGender.getCheckedRadioButtonId();

                String gender = "";

                if (selectedId != -1) {

                    RadioButton selectedRadio =
                            findViewById(selectedId);

                    gender =
                            selectedRadio.getText().toString();

                } else {

                    Toast.makeText(
                            MainActivity.this,
                            "Please select Gender",
                            Toast.LENGTH_SHORT
                    ).show();

                    return;
                }


                // Get selected skills
                String skills = "";

                if (checkAndroid.isChecked()) {
                    skills += "Android ";
                }

                if (checkJava.isChecked()) {
                    skills += "Java ";
                }

                if (skills.isEmpty()) {
                    skills = "No skills selected";
                }


                // Get selected course
                String course =
                        spinnerCourse
                                .getSelectedItem()
                                .toString();

                if (course.equals("Select Course")) {

                    Toast.makeText(
                            MainActivity.this,
                            "Please select Course",
                            Toast.LENGTH_SHORT
                    ).show();

                    return;
                }


                // Create result
                String result =
                        "✓ Registration Successful\n\n" +

                                "Name\n" +
                                name + "\n\n" +

                                "Email\n" +
                                email + "\n\n" +

                                "Mobile\n" +
                                mobile + "\n\n" +

                                "Gender\n" +
                                gender + "\n\n" +

                                "Skills\n" +
                                skills + "\n\n" +

                                "Course\n" +
                                course;


                // Display result
                txtResult.setText(result);

                // Success message
                Toast.makeText(
                        MainActivity.this,
                        "Registration Successful",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}