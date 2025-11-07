package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class ForgotPasswordActivity extends AppCompatActivity {

    EditText usernameOrEmail;
    Button nextBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        usernameOrEmail = findViewById(R.id.usernameOrEmail);
        nextBtn = findViewById(R.id.nextBtn);

        nextBtn.setOnClickListener(v -> {
            String val = usernameOrEmail.getText().toString().trim();
            if (val.isEmpty()) {
                Toast.makeText(this, "Please enter username or email", Toast.LENGTH_SHORT).show();
                return;
            }
            // In real app you'd send email or verify; here we jump to reset screen
            Intent intent = new Intent(ForgotPasswordActivity.this, ResetPasswordActivity.class);
            intent.putExtra("user", val);
            startActivity(intent);
            finish();
        });
    }
}
