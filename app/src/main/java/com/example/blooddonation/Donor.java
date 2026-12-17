package com.example.blooddonation;

public class Donor {
    private int id;
    private String name, age, phone, bloodGroup, city;

    public Donor(int id, String name, String age, String phone, String bloodGroup, String city) {
        this.id=id; this.name=name; this.age=age; this.phone=phone; this.bloodGroup=bloodGroup; this.city=city;
    }
    public Donor(String name, String age, String phone, String bloodGroup, String city) {
        this(0,name,age,phone,bloodGroup,city);
    }
    public int getId(){return id;} public String getName(){return name;}
    public String getAge(){return age;} public String getPhone(){return phone;}
    public String getBloodGroup(){return bloodGroup;} public String getCity(){return city;}
}
