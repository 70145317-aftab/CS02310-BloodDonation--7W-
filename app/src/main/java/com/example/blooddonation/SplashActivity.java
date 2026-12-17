package com.example.blooddonation;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;

public class SplashActivity extends Activity {
    @Override protected void onCreate(Bundle b){
        super.onCreate(b);
        TextView t=new TextView(this); t.setText("🩸\nBLOOD DONATION\nEvery drop matters");
        t.setTextSize(26);t.setGravity(17);t.setTextColor(0xFFB71C1C);t.setBackgroundColor(0xFFFFEBEE);setContentView(t);
        new Handler(Looper.getMainLooper()).postDelayed(()->{
            startActivity(new Intent(this,AuthActivity.class));finish();
        },1200);
    }
}
