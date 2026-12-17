package com.example.blooddonation;

import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class RequestsFragment extends Fragment {
 EditText patient, city, phone;
 Spinner blood;
 DatabaseHelper db;

 private GradientDrawable boxBg() {
  GradientDrawable gd = new GradientDrawable();
  gd.setColor(Color.parseColor("#FFFFFF"));
  gd.setStroke(2, Color.parseColor("#E5C7C7"));
  gd.setCornerRadius(16f);
  return gd;
 }

 @Override
 public View onCreateView(LayoutInflater i, ViewGroup c, Bundle b) {
  ScrollView s = new ScrollView(getContext());
  s.setBackgroundColor(Color.parseColor("#FFFDFD"));

  LinearLayout l = new LinearLayout(getContext());
  l.setPadding(24, 28, 24, 24);
  l.setOrientation(LinearLayout.VERTICAL);
  l.setBackgroundColor(Color.parseColor("#FFFDFD"));
  s.addView(l);

  TextView t = new TextView(getContext());
  t.setText("Request Blood");
  t.setTextSize(24);
  t.setTypeface(null, Typeface.BOLD);
  t.setTextColor(Color.parseColor("#1C1B1F"));
  l.addView(t);

  patient = field(l, "Patient name", 22);
  city = field(l, "City", 16);
  phone = field(l, "Contact number", 16);

  blood = new Spinner(getContext());
  blood.setAdapter(new ArrayAdapter<>(
          getContext(),
          android.R.layout.simple_spinner_dropdown_item,
          new String[]{"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"}
  ));
  blood.setBackground(boxBg());
  blood.setPadding(24, 24, 24, 24);
  LinearLayout.LayoutParams spinnerLp = new LinearLayout.LayoutParams(
          LinearLayout.LayoutParams.MATCH_PARENT,
          LinearLayout.LayoutParams.WRAP_CONTENT
  );
  spinnerLp.setMargins(0, 16, 0, 0);
  l.addView(blood, spinnerLp);

  Button save = new Button(getContext());
  save.setText("SUBMIT REQUEST");
  save.setAllCaps(true);
  save.setTextSize(15);
  save.setTypeface(null, Typeface.BOLD);
  save.setTextColor(Color.parseColor("#FFFFFF"));
  GradientDrawable btnBg = new GradientDrawable();
  btnBg.setColor(Color.parseColor("#B71C1C"));
  btnBg.setCornerRadius(16f);
  save.setBackground(btnBg);
  save.setPadding(24, 32, 24, 32);
  LinearLayout.LayoutParams btnLp = new LinearLayout.LayoutParams(
          LinearLayout.LayoutParams.MATCH_PARENT,
          LinearLayout.LayoutParams.WRAP_CONTENT
  );
  btnLp.setMargins(0, 22, 0, 0);
  l.addView(save, btnLp);

  db = new DatabaseHelper(getContext());
  save.setOnClickListener(v -> {
   if (patient.getText().toString().trim().isEmpty()
           || city.getText().toString().trim().isEmpty()
           || phone.getText().toString().trim().isEmpty()) {
    Toast.makeText(getContext(), "Fill all fields", Toast.LENGTH_SHORT).show();
    return;
   }
   long id = db.addRequest(
           patient.getText().toString().trim(),
           blood.getSelectedItem().toString(),
           city.getText().toString().trim(),
           phone.getText().toString().trim()
   );
   if (id != -1 && FirebaseHelper.isConfigured(getContext())) {
    try {
     FirebaseHelper.logActivity("Blood request created");
    } catch (Exception ignored) {
    }
   }
   Toast.makeText(getContext(), id == -1 ? "Request failed" : "Blood request saved", Toast.LENGTH_SHORT).show();
   if (id != -1) {
    patient.setText("");
    city.setText("");
    phone.setText("");
   }
  });

  return s;
 }

 EditText field(LinearLayout l, String hint, int topMarginPx) {
  EditText e = new EditText(getContext());
  e.setHint(hint);
  e.setTextColor(Color.parseColor("#1C1B1F"));
  e.setHintTextColor(Color.parseColor("#5F5B5B"));
  e.setBackground(boxBg());
  e.setPadding(24, 24, 24, 24);
  LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
          LinearLayout.LayoutParams.MATCH_PARENT,
          LinearLayout.LayoutParams.WRAP_CONTENT
  );
  lp.setMargins(0, topMarginPx, 0, 0);
  l.addView(e, lp);
  return e;
 }
}