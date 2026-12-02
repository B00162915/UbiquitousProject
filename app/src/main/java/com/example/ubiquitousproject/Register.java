package com.example.ubiquitousproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Register extends AppCompatActivity {
    private EditText name;
    private EditText email;
    private EditText password;
    private Button registerButton;
    private Button loginButton;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        name = findViewById(R.id.registerName);
        email = findViewById(R.id.registerEmail);
        password = findViewById(R.id.registerPassword);
        registerButton = findViewById(R.id.registerButton);
        loginButton = findViewById(R.id.gotoLoginButton);

        registerButton.setOnClickListener(v -> registerUser());
        loginButton.setOnClickListener(v -> finish());
    }

    private void registerUser(){
        String nameStr = name.getText().toString();
        String emailStr = email.getText().toString();
        String passwordStr = password.getText().toString();

        if(nameStr.isEmpty() || emailStr.isEmpty() || passwordStr.isEmpty()){
            Toast.makeText(this, "Boxes cannot be blank", Toast.LENGTH_SHORT).show();
        }
        else{
            Toast.makeText(this, "Register", Toast.LENGTH_SHORT).show();
        }
    }
}
