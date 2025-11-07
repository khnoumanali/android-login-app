package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText username, password;
    TextView outputMsg, registerLink, forgotLink;
    Button loginBtn, resetBtn;

    private static final String VALID_USERNAME = "admin";
    private static final String VALID_PASSWORD = "12345";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username = findViewById(R.id.username);
        password = findViewById(R.id.password);
        outputMsg = findViewById(R.id.outputMsg);
        registerLink = findViewById(R.id.registerLink);
        forgotLink = findViewById(R.id.forgotLink);
        loginBtn = findViewById(R.id.loginBtn);
        resetBtn = findViewById(R.id.resetBtn);

        loginBtn.setOnClickListener(v -> login(v));
        resetBtn.setOnClickListener(v -> resetFields(v));

        registerLink.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, RegisterActivity.class)));
        forgotLink.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ForgotPasswordActivity.class)));
    }

    public void login(View v) {
        String user = username.getText().toString().trim();
        String pass = password.getText().toString().trim();

        if (user.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (user.equals(VALID_USERNAME) && pass.equals(VALID_PASSWORD)) {
            Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MainActivity.this, HomeActivity.class);
            intent.putExtra("username", user);
            startActivity(intent);
            finish();
        } else {
            outputMsg.setText("Invalid username or password");
            Toast.makeText(this, "Login Failed", Toast.LENGTH_SHORT).show();
        }
    }

    public void resetFields(View v) {
        username.setText("");
        password.setText("");
        outputMsg.setText("");
        Toast.makeText(this, "Fields Reset", Toast.LENGTH_SHORT).show();
    }
}
