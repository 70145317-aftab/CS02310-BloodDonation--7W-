package com.example.blooddonation;

import android.content.*;
import android.database.Cursor;
import android.database.sqlite.*;
import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {
    public DatabaseHelper(Context c){ super(c,"BloodDonation.db",null,1); }
    @Override public void onCreate(SQLiteDatabase db){
        db.execSQL("CREATE TABLE donors(id INTEGER PRIMARY KEY AUTOINCREMENT,name TEXT,age TEXT,phone TEXT,blood TEXT,city TEXT)");
        db.execSQL("CREATE TABLE requests(id INTEGER PRIMARY KEY AUTOINCREMENT,patient TEXT,blood TEXT,city TEXT,phone TEXT)");
    }
    @Override public void onUpgrade(SQLiteDatabase db,int oldV,int newV){
        db.execSQL("DROP TABLE IF EXISTS donors"); db.execSQL("DROP TABLE IF EXISTS requests"); onCreate(db);
    }
    public long addDonor(Donor d){
        ContentValues v=new ContentValues(); v.put("name",d.getName());v.put("age",d.getAge());v.put("phone",d.getPhone());v.put("blood",d.getBloodGroup());v.put("city",d.getCity());
        return getWritableDatabase().insert("donors",null,v);
    }
    public int updateDonor(Donor d){
        ContentValues v=new ContentValues();v.put("name",d.getName());v.put("age",d.getAge());v.put("phone",d.getPhone());v.put("blood",d.getBloodGroup());v.put("city",d.getCity());
        return getWritableDatabase().update("donors",v,"id=?",new String[]{String.valueOf(d.getId())});
    }
    public int deleteDonor(int id){return getWritableDatabase().delete("donors","id=?",new String[]{String.valueOf(id)});}
    public ArrayList<Donor> getDonors(String blood,String city){
        ArrayList<Donor> list=new ArrayList<>();
        Cursor c=getReadableDatabase().rawQuery("SELECT * FROM donors WHERE blood LIKE ? AND city LIKE ? ORDER BY name",
            new String[]{blood==null||blood.isEmpty()?"%":blood,city==null||city.isEmpty()?"%":"%"+city+"%"});
        try { while(c.moveToNext()) list.add(new Donor(c.getInt(0),c.getString(1),c.getString(2),c.getString(3),c.getString(4),c.getString(5))); }
        finally { c.close(); } return list;
    }
    public Donor getDonor(int id){
        Cursor c=getReadableDatabase().rawQuery("SELECT * FROM donors WHERE id=?",new String[]{String.valueOf(id)});
        try { if(c.moveToFirst()) return new Donor(c.getInt(0),c.getString(1),c.getString(2),c.getString(3),c.getString(4),c.getString(5)); }
        finally {c.close();} return null;
    }
    public long addRequest(String patient,String blood,String city,String phone){
        ContentValues v=new ContentValues();v.put("patient",patient);v.put("blood",blood);v.put("city",city);v.put("phone",phone);
        return getWritableDatabase().insert("requests",null,v);
    }
    public Cursor getRequests(){return getReadableDatabase().rawQuery("SELECT * FROM requests ORDER BY id DESC",null);}
}
