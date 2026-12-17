package com.example.blooddonation;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.google.firebase.auth.FirebaseAuth;

public class ProfileFragment extends Fragment {

 private GradientDrawable boxBg() {
  GradientDrawable gd = new GradientDrawable();
  gd.setColor(Color.parseColor("#FFFFFF"));
  gd.setStroke(2, Color.parseColor("#E5C7C7"));
  gd.setCornerRadius(16f);
  return gd;
 }

 private void styleRedButton(Button btn, int topMarginPx) {
  GradientDrawable bg = new GradientDrawable();
  bg.setColor(Color.parseColor("#B71C1C"));
  bg.setCornerRadius(16f);

  btn.setBackground(bg);
  btn.setTextColor(Color.parseColor("#FFFFFF"));
  btn.setTypeface(null, Typeface.BOLD);
  btn.setAllCaps(true);
  btn.setTextSize(15);
  btn.setPadding(24, 32, 24, 32);

  LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
          LinearLayout.LayoutParams.MATCH_PARENT,
          LinearLayout.LayoutParams.WRAP_CONTENT
  );
  lp.setMargins(0, topMarginPx, 0, 0);
  btn.setLayoutParams(lp);
 }

 @Override
 public View onCreateView(LayoutInflater i, ViewGroup c, Bundle b) {
  LinearLayout l = new LinearLayout(getContext());
  l.setPadding(24, 32, 24, 24);
  l.setOrientation(LinearLayout.VERTICAL);
  l.setBackgroundColor(Color.parseColor("#FFFDFD"));

  TextView t = new TextView(getContext());
  t.setText("My Profile & Settings");
  t.setTextSize(24);
  t.setTypeface(null, Typeface.BOLD);
  t.setTextColor(Color.parseColor("#1C1B1F"));
  l.addView(t);

  EditText name = new EditText(getContext());
  name.setHint("Display name");
  name.setSingleLine(true);
  name.setTextColor(Color.parseColor("#1C1B1F"));
  name.setHintTextColor(Color.parseColor("#5F5B5B"));
  name.setBackground(boxBg());
  name.setPadding(24, 24, 24, 24);
  LinearLayout.LayoutParams nameLp = new LinearLayout.LayoutParams(
          LinearLayout.LayoutParams.MATCH_PARENT,
          LinearLayout.LayoutParams.WRAP_CONTENT
  );
  nameLp.setMargins(0, 22, 0, 0);
  l.addView(name, nameLp);

  Button save = new Button(getContext());
  save.setText("Save Preference");
  styleRedButton(save, 18);
  l.addView(save);

  TextView status = new TextView(getContext());
  status.setTextSize(14);
  status.setTextColor(Color.parseColor("#5F5B5B"));
  LinearLayout.LayoutParams statusLp = new LinearLayout.LayoutParams(
          LinearLayout.LayoutParams.MATCH_PARENT,
          LinearLayout.LayoutParams.WRAP_CONTENT
  );
  statusLp.setMargins(0, 22, 0, 0);
  l.addView(status, statusLp);

  Button logout = new Button(getContext());
  logout.setText("Logout");
  styleRedButton(logout, 18);
  l.addView(logout);

  SharedPreferences p = getContext().getSharedPreferences("user_settings", Context.MODE_PRIVATE);
  name.setText(p.getString("display_name", ""));

  save.setOnClickListener(v -> {
   p.edit().putString("display_name", name.getText().toString().trim()).apply();
   Toast.makeText(getContext(), "Preference saved", Toast.LENGTH_SHORT).show();
  });

  status.setText(FirebaseHelper.isConfigured(getContext()) ? "Firebase configured" : "Firebase setup pending");

  logout.setOnClickListener(v -> {
   if (FirebaseHelper.isConfigured(getContext())) {
    FirebaseAuth.getInstance().signOut();
   }
   startActivity(new Intent(getContext(), AuthActivity.class));
   getActivity().finish();
  });

  return l;
 }
}