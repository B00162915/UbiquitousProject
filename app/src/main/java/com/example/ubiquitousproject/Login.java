package com.example.ubiquitousproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Login extends AppCompatActivity {
    private EditText email;
    private EditText password;
    private Button loginButton;
    private Button registerButton;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email = findViewById(R.id.loginEmail);
        password = findViewById(R.id.loginPassword);
        loginButton = findViewById(R.id.loginButton);
        registerButton = findViewById(R.id.gotoRegisterButton);

        loginButton.setOnClickListener(v -> loginUser());
        //register doesnt work yet still gotta make that page
        registerButton.setOnClickListener(v -> {
            Intent intent = new Intent(Login.this, Register.class);
            startActivity(intent);
        });
    }

    private void loginUser(){
        String emailStr = email.getText().toString();
        String passwordStr = password.getText().toString();

        if(emailStr.isEmpty() || passwordStr.isEmpty()){ //toast for error is fine prob dont need to change
            Toast.makeText(this, "Email and password cant be empty", Toast.LENGTH_SHORT).show();
        }
        else{ //DOES NOT WORK FIREBASE NOT CONNECTED TOAST FOR DEBUGGING
            Toast.makeText(this,"Login", Toast.LENGTH_SHORT).show();
        }
    }
}
