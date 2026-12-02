package com.example.ubiquitousproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Objects;

public class Login extends AppCompatActivity {
    private EditText email;
    private EditText password;
    private Button loginButton;
    private Button registerButton;
    private FirebaseAuth auth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email = findViewById(R.id.loginEmail);
        password = findViewById(R.id.loginPassword);
        loginButton = findViewById(R.id.loginButton);
        registerButton = findViewById(R.id.gotoRegisterButton);

        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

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
                if(task.isSuccessful()){
                    String userID = auth.getCurrentUser().getUid();

                    db.collection("users").document(userID).get().addOnSuccessListener(v -> {
                        loginButton.setEnabled(true);

                        if(v.exists()){
                            String role = v.getString("role");
                            Intent intent;

                            if("admin".equals(role)){
                                intent = new Intent(Login.this, adminDashboard.class);
                            }
                            else{
                                intent = new Intent(Login.this, MainActivity.class);
                            }
                            startActivity(intent);
                            finish();
                        }
                        else{
                            Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show();
                        }
                    }).addOnFailureListener(e -> {
                        loginButton.setEnabled(true);
                        String error = task.getException() != null ? task.getException().getMessage() : "Login failed";
                        Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
                    });
                }
            });
        }
    }
}