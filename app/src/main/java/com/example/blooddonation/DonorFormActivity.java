package com.example.blooddonation;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class DonorFormActivity extends AppCompatActivity {
    EditText name,age,phone,city; Spinner blood; DatabaseHelper db; int editId=-1;
    String[] groups={"A+","A-","B+","B-","AB+","AB-","O+","O-"};
    @Override protected void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_donor_form);db=new DatabaseHelper(this);
        name=findViewById(R.id.name);age=findViewById(R.id.age);phone=findViewById(R.id.phone);city=findViewById(R.id.city);blood=findViewById(R.id.blood);
        blood.setAdapter(new ArrayAdapter<>(this,android.R.layout.simple_spinner_dropdown_item,groups));
        editId=getIntent().getIntExtra("donor_id",-1);
        if(editId!=-1){Donor d=db.getDonor(editId);if(d!=null){name.setText(d.getName());age.setText(d.getAge());phone.setText(d.getPhone());city.setText(d.getCity());for(int i=0;i<groups.length;i++)if(groups[i].equals(d.getBloodGroup()))blood.setSelection(i);}}
        findViewById(R.id.save).setOnClickListener(v->save());
    }
    void save(){
        String n=name.getText().toString().trim(),a=age.getText().toString().trim(),p=phone.getText().toString().trim(),c=city.getText().toString().trim();
        if(n.isEmpty()||a.isEmpty()||p.isEmpty()||c.isEmpty()){Toast.makeText(this,"Please fill all fields",Toast.LENGTH_SHORT).show();return;}
        Donor d=new Donor(editId==-1?0:editId,n,a,p,blood.getSelectedItem().toString(),c);
        long result=editId==-1?db.addDonor(d):db.updateDonor(d);
        if(result!=-1){if(FirebaseHelper.isConfigured(this))try{FirebaseHelper.logActivity(editId==-1?"Donor created":"Donor updated");}catch(Exception ignored){} Toast.makeText(this,editId==-1?"Donor saved":"Donor updated",Toast.LENGTH_SHORT).show();finish();}
        else Toast.makeText(this,"Could not save donor",Toast.LENGTH_SHORT).show();
    }
}
