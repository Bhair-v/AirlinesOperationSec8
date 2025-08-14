package user;

import java.time.LocalDate;

public abstract class User {
    protected final long nId;
    protected String name, address, email, phone;
    protected final String gender;
    protected final LocalDate dob;

    public User() {
        this.nId=0;
        name=address=email=phone=gender="TBA";
        dob=null;
    }

    public User(long nId, String gender, LocalDate dob, String name, String address, String email, String phone) {
        this.nId = nId;
        this.gender = gender;
        this.dob = dob;
        this.name = name;
        this.address = address;
        this.email = email;
        this.phone = phone;
    }

    public long getnId() {
        return nId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getGender() {
        return gender;
    }

    public LocalDate getDob() {
        return dob;
    }

    public final void changePassword(String pw, String newPW, String confirmedPw){
        //....
    }

    public abstract void showUserInfo();
}
