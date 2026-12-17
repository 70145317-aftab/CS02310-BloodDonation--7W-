package com.example.blooddonation;

import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.app.AlertDialog;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class DonorDetailsActivity extends AppCompatActivity {
    DatabaseHelper db; Donor donor;
    @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_donor_details);db=new DatabaseHelper(this);
        load();
        findViewById(R.id.edit).setOnClickListener(v->{Intent i=new Intent(this,DonorFormActivity.class);i.putExtra("donor_id",donor.getId());startActivity(i);});
        findViewById(R.id.delete).setOnClickListener(v->new AlertDialog.Builder(this).setTitle("Delete donor?").setMessage("This record will be removed.")
            .setPositiveButton("Delete",(d,w)->{db.deleteDonor(donor.getId());if(FirebaseHelper.isConfigured(this))try{FirebaseHelper.logActivity("Donor deleted");}catch(Exception ignored){} Toast.makeText(this,"Donor deleted",Toast.LENGTH_SHORT).show();finish();})
            .setNegativeButton("Cancel",null).show());
        findViewById(R.id.contact).setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_DIAL, Uri.parse("tel:"+donor.getPhone()));startActivity(i);});
    }
    void load(){
        donor=db.getDonor(getIntent().getIntExtra("donor_id",-1));if(donor==null){finish();return;}
        ((TextView)findViewById(R.id.details)).setText("Name: "+donor.getName()+"\nAge: "+donor.getAge()+"\nPhone: "+donor.getPhone()+"\nBlood Group: "+donor.getBloodGroup()+"\nCity: "+donor.getCity());
    }
    @Override protected void onResume(){super.onResume();if(db!=null&&findViewById(R.id.details)!=null)load();}
}
