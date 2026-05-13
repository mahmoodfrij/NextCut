package com.example.nextcut;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseUser;

public class Logo extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_logo);
        new Handler().postDelayed(() -> {
            FirebaseUser user = FirebaseRef.firebaseAuth.getCurrentUser();
            if( user == null ) {
                startActivity(new Intent(Logo.this, SignInActivity.class));
                finish();
            }else{
                startActivity(new Intent(Logo.this, MainActivity.class));
                finish();
            }
        }, 3000);
    }
}