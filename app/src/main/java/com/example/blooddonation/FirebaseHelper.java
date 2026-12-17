package com.example.blooddonation;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.database.FirebaseDatabase;
import java.util.HashMap;
import java.util.Map;

/* Firebase calls are enabled after adding your own app/google-services.json. */
public class FirebaseHelper {
    public static boolean isConfigured(Context c){ return FirebaseApp.getApps(c).size()>0; }
    public static FirebaseAuth auth(){ return FirebaseAuth.getInstance(); }
    public static void saveUserProfile(String uid,String name,String email){
        Map<String,Object> data=new HashMap<>(); data.put("name",name);data.put("email",email);
        FirebaseFirestore.getInstance().collection("users").document(uid).set(data);
    }
    public static void updateUserProfile(String uid,String name,String email){ saveUserProfile(uid,name,email); }
    public static void readUserProfile(String uid, com.google.android.gms.tasks.OnSuccessListener<com.google.firebase.firestore.DocumentSnapshot> success){
        FirebaseFirestore.getInstance().collection("users").document(uid).get().addOnSuccessListener(success);
    }
    public static void deleteUserProfile(String uid){ FirebaseFirestore.getInstance().collection("users").document(uid).delete(); }
    public static void logActivity(String action){
        Map<String,Object> data=new HashMap<>();data.put("action",action);data.put("createdAt",System.currentTimeMillis());
        FirebaseDatabase.getInstance().getReference("activity_logs").push().setValue(data);
    }
}
