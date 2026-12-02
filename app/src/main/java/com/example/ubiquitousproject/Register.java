package com.example.ubiquitousproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserProfileChangeRequest;

public class Register extends AppCompatActivity {
    private EditText name;
    private EditText email;
    private EditText password;
    private Button registerButton;
    private Button loginButton;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        name = findViewById(R.id.registerName);
        email = findViewById(R.id.registerEmail);
        password = findViewById(R.id.registerPassword);
        registerButton = findViewById(R.id.registerButton);
        loginButton = findViewById(R.id.gotoLoginButton);

        auth = FirebaseAuth.getInstance();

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
            registerButton.setEnabled(false);

            auth.createUserWithEmailAndPassword(emailStr, passwordStr).addOnCompleteListener(this, task -> {
                registerButton.setEnabled(true);

                if(task.isSuccessful()){
                    FirebaseUser user = auth.getCurrentUser();

                    if(user != null){
                        UserProfileChangeRequest userProfileChangeRequest = new UserProfileChangeRequest
                                .Builder()
                                .setDisplayName(nameStr)
                                .build();

                        user.updateProfile(userProfileChangeRequest);
                    }

                    Toast.makeText(this, "Account created", Toast.LENGTH_SHORT).show();
                    finish();
                }
                else{
                    String error = task.getException() != null ? task.getException().getMessage() : "Registration failed";
                    Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
                }
            });
        }
    }
}
