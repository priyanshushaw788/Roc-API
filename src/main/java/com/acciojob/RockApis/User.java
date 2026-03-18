package com.acciojob.RockApis;

public class User {
    private int userId;
    private String name;
    private int age;
    private String email;
    private String mobNo;
private String country;

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public User() {
    }

    public User(int userId, String name, int age, String email, String mobNo,String country) {
        this.userId = userId;
        this.name = name;
        this.age = age;
        this.email = email;
        this.mobNo = mobNo;
        this.country = country;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobNo() {
        return mobNo;
    }

    public void setMobNo(String mobNo) {
        this.mobNo = mobNo;
    }


}
