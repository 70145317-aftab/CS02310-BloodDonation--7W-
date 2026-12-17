package com.example.blooddonation;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

 private void styleRedButton(Button btn, int topMarginPx) {
  GradientDrawable bg = new GradientDrawable();
  bg.setColor(Color.parseColor("#B71C1C"));
  bg.setCornerRadius(16f);

  btn.setBackground(bg);
  btn.setTextColor(Color.parseColor("#FFFFFF"));
  btn.setTypeface(null, Typeface.BOLD);
  btn.setAllCaps(true);
  btn.setTextSize(15);
  btn.setPadding(24, 34, 24, 34);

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

  TextView title = new TextView(getContext());
  title.setText("Blood Donation\nSave a Life Today");
  title.setTextSize(25);
  title.setTypeface(null, Typeface.BOLD);
  title.setTextColor(0xFFB71C1C);
  l.addView(title);

  Button add = new Button(getContext());
  add.setText("Register Donor");
  styleRedButton(add, 28);
  l.addView(add);
  add.setOnClickListener(v -> startActivity(new Intent(getContext(), DonorFormActivity.class)));

  Button find = new Button(getContext());
  find.setText("Find Donors");
  styleRedButton(find, 18);
  l.addView(find);
  find.setOnClickListener(v -> ((MainActivity) getActivity()).findViewById(R.id.bottomNav).findViewById(R.id.nav_donors).performClick());

  Button req = new Button(getContext());
  req.setText("Request Blood");
  styleRedButton(req, 18);
  l.addView(req);
  req.setOnClickListener(v -> ((MainActivity) getActivity()).findViewById(R.id.bottomNav).findViewById(R.id.nav_requests).performClick());

  return l;
 }
}