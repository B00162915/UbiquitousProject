package com.example.ubiquitousproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class Login extends AppCompatActivity {
    private EditText email;
    private EditText password;
    private Button loginButton;
    private Button registerButton;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email = findViewById(R.id.loginEmail);
        password = findViewById(R.id.loginPassword);
        loginButton = findViewById(R.id.loginButton);
        registerButton = findViewById(R.id.gotoRegisterButton);

        auth = FirebaseAuth.getInstance();

        loginButton.setOnClickListener(v -> loginUser());
        registerButton.setOnClickListener(v -> {
            Intent intent = new Intent(Login.this, Register.class);
            startActivity(intent);
        });
    }

    private void loginUser(){
        String emailStr = email.getText().toString();
        String passwordStr = password.getText().toString();

        if(emailStr.isEmpty() || passwordStr.isEmpty()){
            Toast.makeText(this, "Email and password cant be empty", Toast.LENGTH_SHORT).show();
        }
        else{
            loginButton.setEnabled(false);
            auth.signInWithEmailAndPassword(emailStr, passwordStr).addOnCompleteListener(this, task -> {
                loginButton.setEnabled(true);

                if(task.isSuccessful()){
                    Toast.makeText(this, "Login", Toast.LENGTH_SHORT).show();

                    finish();
                }
                else{
                    String error = task.getException() != null ? task.getException().getMessage() : "Login failed";
                    Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
                }
            });
        }
    }
}
