package com.example.blooddonation;

import android.content.Intent;
import android.content.res.ColorStateList;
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
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class DonorsFragment extends Fragment {
 DatabaseHelper db;
 RecyclerView list;
 EditText city;
 Spinner blood;
 ArrayList<Donor> data;

 @Nullable
 @Override
 public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
  LinearLayout root = new LinearLayout(getContext());
  root.setOrientation(LinearLayout.VERTICAL);
  root.setBackgroundColor(Color.parseColor("#FFFDFD"));
  root.setPadding(36, 36, 36, 20);

  TextView title = new TextView(getContext());
  title.setText("Find Donors");
  title.setTextSize(24);
  title.setTypeface(null, Typeface.BOLD);
  title.setTextColor(Color.parseColor("#1C1B1F"));
  root.addView(title);

  GradientDrawable fieldBg = new GradientDrawable();
  fieldBg.setColor(Color.parseColor("#FFFFFF"));
  fieldBg.setStroke(2, Color.parseColor("#E5C7C7"));
  fieldBg.setCornerRadius(16f);

  blood = new Spinner(getContext());
  String[] groups = {"All", "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
  ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
          getContext(),
          android.R.layout.simple_spinner_dropdown_item,
          groups
  );
  blood.setAdapter(spinnerAdapter);
  blood.setBackground(fieldBg);
  blood.setPadding(24, 24, 24, 24);
  LinearLayout.LayoutParams spinnerParams = new LinearLayout.LayoutParams(
          LinearLayout.LayoutParams.MATCH_PARENT,
          LinearLayout.LayoutParams.WRAP_CONTENT
  );
  spinnerParams.setMargins(0, 24, 0, 0);
  root.addView(blood, spinnerParams);

  GradientDrawable cityBg = new GradientDrawable();
  cityBg.setColor(Color.parseColor("#FFFFFF"));
  cityBg.setStroke(2, Color.parseColor("#E5C7C7"));
  cityBg.setCornerRadius(16f);

  city = new EditText(getContext());
  city.setHint("City (optional)");
  city.setSingleLine(true);
  city.setTextColor(Color.parseColor("#1C1B1F"));
  city.setHintTextColor(Color.parseColor("#5F5B5B"));
  city.setBackground(cityBg);
  city.setPadding(28, 26, 28, 26);
  LinearLayout.LayoutParams cityParams = new LinearLayout.LayoutParams(
          LinearLayout.LayoutParams.MATCH_PARENT,
          LinearLayout.LayoutParams.WRAP_CONTENT
  );
  cityParams.setMargins(0, 20, 0, 0);
  root.addView(city, cityParams);

  Button search = new Button(getContext());
  search.setText("SEARCH");
  search.setAllCaps(true);
  search.setTextSize(15);
  search.setTypeface(null, Typeface.BOLD);
  search.setTextColor(Color.parseColor("#FFFFFF"));
  search.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#B71C1C")));
  LinearLayout.LayoutParams searchParams = new LinearLayout.LayoutParams(
          LinearLayout.LayoutParams.MATCH_PARENT,
          LinearLayout.LayoutParams.WRAP_CONTENT
  );
  searchParams.setMargins(0, 22, 0, 0);
  root.addView(search, searchParams);

  list = new RecyclerView(getContext());
  list.setLayoutManager(new LinearLayoutManager(getContext()));
  LinearLayout.LayoutParams listParams = new LinearLayout.LayoutParams(
          LinearLayout.LayoutParams.MATCH_PARENT,
          0,
          1f
  );
  listParams.setMargins(0, 24, 0, 0);
  root.addView(list, listParams);

  db = new DatabaseHelper(getContext());
  search.setOnClickListener(v -> refresh());
  refresh();
  return root;
 }

 void refresh() {
  String b = blood.getSelectedItem().toString();
  data = db.getDonors(b.equals("All") ? "" : b, city.getText().toString().trim());
  list.setAdapter(new DonorAdapter(data, d -> {
   Intent x = new Intent(getContext(), DonorDetailsActivity.class);
   x.putExtra("donor_id", d.getId());
   startActivity(x);
  }));
  if (data.isEmpty()) {
   Toast.makeText(getContext(), "No donors found", Toast.LENGTH_SHORT).show();
  }
 }

 @Override
 public void onResume() {
  super.onResume();
  if (db != null && list != null) {
   refresh();
  }
 }
}