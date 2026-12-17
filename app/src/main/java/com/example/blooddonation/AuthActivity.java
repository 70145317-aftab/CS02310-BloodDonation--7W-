package com.example.blooddonation;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class AuthActivity extends AppCompatActivity {
    LinearLayout root;
    EditText email, password, name;
    Button action, switchMode;
    boolean signup = false;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        showForm();
    }

    private GradientDrawable boxBg() {
        GradientDrawable gd = new GradientDrawable();
        gd.setColor(Color.parseColor("#FFFFFF"));
        gd.setStroke(2, Color.parseColor("#E5C7C7"));
        gd.setCornerRadius(16f);
        return gd;
    }

    void showForm() {
        root = new LinearLayout(this);
        root.setPadding(32, 48, 32, 24);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setBackgroundColor(Color.parseColor("#FFFDFD"));

        TextView title = new TextView(this);
        title.setText(signup ? "Create Account" : "Welcome Back");
        title.setTextSize(26);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(0xFFB71C1C);
        LinearLayout.LayoutParams titleLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        root.addView(title, titleLp);

        if (signup) {
            name = field("Full name", InputType.TYPE_CLASS_TEXT, 24);
            root.addView(name);
        }

        email = field("Email", InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS, signup ? 16 : 24);
        root.addView(email);

        password = field("Password", InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD, 16);
        root.addView(password);

        action = new Button(this);
        action.setText(signup ? "Sign Up" : "Login");
        action.setAllCaps(true);
        action.setTextSize(15);
        action.setTypeface(null, Typeface.BOLD);
        action.setTextColor(Color.parseColor("#FFFFFF"));
        GradientDrawable actionBg = new GradientDrawable();
        actionBg.setColor(Color.parseColor("#B71C1C"));
        actionBg.setCornerRadius(16f);
        action.setBackground(actionBg);
        action.setPadding(24, 34, 24, 34);
        LinearLayout.LayoutParams actionLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        actionLp.setMargins(0, 24, 0, 0);
        root.addView(action, actionLp);

        switchMode = new Button(this);
        switchMode.setText(signup ? "Already have an account? Login" : "Create new account");
        switchMode.setAllCaps(false);
        switchMode.setTextSize(14);
        switchMode.setTypeface(null, Typeface.BOLD);
        switchMode.setTextColor(Color.parseColor("#B71C1C"));
        GradientDrawable switchBg = new GradientDrawable();
        switchBg.setColor(Color.parseColor("#FFFFFF"));
        switchBg.setStroke(2, Color.parseColor("#E5C7C7"));
        switchBg.setCornerRadius(16f);
        switchMode.setBackground(switchBg);
        switchMode.setPadding(24, 28, 24, 28);
        LinearLayout.LayoutParams switchLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        switchLp.setMargins(0, 14, 0, 0);
        root.addView(switchMode, switchLp);

        setContentView(root);
        action.setOnClickListener(v -> submit());
        switchMode.setOnClickListener(v -> {
            signup = !signup;
            showForm();
        });
    }

    EditText field(String hint, int type, int topMarginPx) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setInputType(type);
        e.setSingleLine(true);
        e.setTextColor(Color.parseColor("#1C1B1F"));
        e.setHintTextColor(Color.parseColor("#5F5B5B"));
        e.setBackground(boxBg());
        e.setPadding(24, 24, 24, 24);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        lp.setMargins(0, topMarginPx, 0, 0);
        e.setLayoutParams(lp);
        return e;
    }

    void submit() {
        String em = email.getText().toString().trim(), pw = password.getText().toString();
        if (em.isEmpty() || pw.length() < 6 || (signup && name.getText().toString().trim().isEmpty())) {
            Toast.makeText(this, "Complete all fields. Password needs 6 characters.", Toast.LENGTH_LONG).show();
            return;
        }
        if (!FirebaseHelper.isConfigured(this)) {
            Toast.makeText(this, "Demo mode: Firebase is not connected yet.", Toast.LENGTH_LONG).show();
            openHome();
            return;
        }
        FirebaseAuth a = FirebaseHelper.auth();
        if (signup) {
            a.createUserWithEmailAndPassword(em, pw)
                    .addOnSuccessListener(r -> {
                        FirebaseHelper.saveUserProfile(r.getUser().getUid(), name.getText().toString().trim(), em);
                        openHome();
                    })
                    .addOnFailureListener(e -> Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show());
        } else {
            a.signInWithEmailAndPassword(em, pw)
                    .addOnSuccessListener(r -> openHome())
                    .addOnFailureListener(e -> Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show());
        }
    }

    void openHome() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}