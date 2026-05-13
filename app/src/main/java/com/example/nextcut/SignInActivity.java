package com.example.nextcut;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;

public class SignInActivity extends AppCompatActivity {

    private Button signupBtn;
    private Button signinBtn;
    private EditText emailET;
    private EditText passwordET;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);
        emailET = findViewById(R.id.email_signin);
        passwordET = findViewById(R.id.password_signin);
        signinBtn = findViewById(R.id.signin_signin);
        signupBtn = findViewById(R.id.signup_signin);

        signinBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String email = emailET.getText().toString();
                String password = passwordET.getText().toString();
                // valid data
                // if yes

                FirebaseRef.firebaseAuth.signInWithEmailAndPassword(email,password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        Log.d("sdfdsfdfdf","fdsfdf" + task.isSuccessful());

                       if( task.isSuccessful()){
                           Log.d("sdfdsfdfdf","fdsfdf" + task.isSuccessful());
                           Intent intent = new Intent(SignInActivity.this,MainActivity.class);
                           startActivity(intent);
                       }
                    }
                });
            }
        });

        signupBtn.setOnClickListener(v -> {
            Intent intent = new Intent(SignInActivity.this, SignUpActivity.class);
            startActivity(intent);
        });
    }
}