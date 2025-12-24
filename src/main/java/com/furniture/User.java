package com.furniture;
public abstract class User {
    protected String Username,UserID,UserEmail,UserPassword;

    public User(){}
    public User(String Username,String UserId,String UserEmail,String UserPassword)
        {   this.UserEmail=UserEmail;
    this.UserID=UserId;
    this.UserPassword=UserPassword;
    this.Username=Username;}
    public String getusername(){
        return this.Username;
    }
    public String getuserid(){
        return this.UserID;
    }
    public String getuseremail(){
        return this.UserEmail;
    }
    public String getuserpassword(){
        return this.UserPassword;
    }
    public boolean login(String password,String UserEmail){
        if(password!=null&&this.UserPassword!=null){
        if(this.UserPassword.equals(password)&&(this.UserEmail.equals(UserEmail))){System.out.println("successful log in:");
            return true;}}
        else{
            System.out.println("incorrect email or password please try again:");
            return false;
        }
        return false;
    }

}
