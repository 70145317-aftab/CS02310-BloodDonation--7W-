package com.example.blooddonation;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.graphics.Typeface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class DonorAdapter extends RecyclerView.Adapter<DonorAdapter.Holder> {
 public interface Click {
  void onClick(Donor d);
 }

 ArrayList<Donor> data;
 Click click;

 public DonorAdapter(ArrayList<Donor> d, Click c) {
  data = d;
  click = c;
 }

 @Override
 public Holder onCreateViewHolder(ViewGroup p, int v) {
  TextView t = new TextView(p.getContext());

  RecyclerView.LayoutParams lp = new RecyclerView.LayoutParams(
          ViewGroup.LayoutParams.MATCH_PARENT,
          ViewGroup.LayoutParams.WRAP_CONTENT
  );
  lp.setMargins(0, 0, 0, 18);
  t.setLayoutParams(lp);

  GradientDrawable cardBg = new GradientDrawable();
  cardBg.setColor(Color.parseColor("#FFFFFF"));
  cardBg.setStroke(2, Color.parseColor("#E5C7C7"));
  cardBg.setCornerRadius(16f);

  t.setBackground(cardBg);
  t.setPadding(28, 24, 28, 24);
  t.setTextSize(16);
  t.setLineSpacing(8f, 1.15f);
  t.setTextColor(Color.parseColor("#5F5B5B"));

  return new Holder(t);
 }

 @Override
 public void onBindViewHolder(Holder h, int p) {
  Donor d = data.get(p);
  String line1 = d.getName() + " • " + d.getBloodGroup();
  String line2 = d.getCity() + " | " + d.getPhone();
  String fullText = line1 + "\n" + line2;

  SpannableString styled = new SpannableString(fullText);
  styled.setSpan(new StyleSpan(Typeface.BOLD), 0, line1.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
  styled.setSpan(new ForegroundColorSpan(Color.parseColor("#1C1B1F")), 0, line1.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

  String bloodGroup = d.getBloodGroup();
  int bloodStart = line1.lastIndexOf(bloodGroup);
  if (bloodStart >= 0) {
   styled.setSpan(
           new ForegroundColorSpan(Color.parseColor("#B71C1C")),
           bloodStart,
           bloodStart + bloodGroup.length(),
           Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
   );
  }

  h.text.setText(styled);
  h.text.setOnClickListener(v -> click.onClick(d));
 }

 @Override
 public int getItemCount() {
  return data.size();
 }

 static class Holder extends RecyclerView.ViewHolder {
  TextView text;

  Holder(View v) {
   super(v);
   text = (TextView) v;
  }
 }
}