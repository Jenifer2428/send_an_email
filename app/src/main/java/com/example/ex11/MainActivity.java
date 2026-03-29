package com.example.ex11;

import android.annotation.SuppressLint;
import android.content.Intent;

import android.os.Bundle;

import android.util.Log;

import android.view.View;

import android.widget.Button;

import android.widget.EditText;

import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etTo, etSubject, etMessage;

    private Button btnSend;

    @SuppressLint("MissingInflatedId")
    @Override

    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        etTo = findViewById(R.id.editTextText2);

        etSubject = findViewById(R.id.editTextText3);

        etMessage = findViewById(R.id.editTextText6);

        btnSend = findViewById(R.id.button);

// Button click listener

        btnSend.setOnClickListener(new View.OnClickListener() {

            @Override

            public void onClick(View view) {

                sendEmail();

            }

        });

    }

    private void sendEmail() {

        String to = etTo.getText().toString().trim();

        String subject = etSubject.getText().toString().trim();

        String message = etMessage.getText().toString().trim();

        if (to.isEmpty() || subject.isEmpty() || message.isEmpty()) {

            Toast.makeText(MainActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();

            return;

        }

        Intent emailIntent = new Intent(Intent.ACTION_SEND);

        emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{to});

        emailIntent.putExtra(Intent.EXTRA_SUBJECT, subject);

        emailIntent.putExtra(Intent.EXTRA_TEXT, message);

        emailIntent.setType("message/rfc822");

        try {

            startActivity(Intent.createChooser(emailIntent, "Send Email"));

            Log.i("Email", "Email intent launched successfully");

        } catch (android.content.ActivityNotFoundException ex) {

            Toast.makeText(MainActivity.this,

                    "No email client installed.",

                    Toast.LENGTH_SHORT).show();

        }

    }

}
