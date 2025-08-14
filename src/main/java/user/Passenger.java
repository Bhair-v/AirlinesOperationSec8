package user;

import java.time.LocalDate;

public class Passenger {
    private long nId;
    private String name, ppNo, gender, address, email, phone;
    private LocalDate dob;


    public Passenger() {
        this.nId=0;
        name = ppNo = gender = address = email = phone = "TBA";
        dob = null;
    }

    public Passenger(long nId, String name, String ppNo, String gender, String address, String email, String phone, LocalDate dob) {
        this.nId = nId;
        this.name = name;
        this.ppNo = ppNo;
        this.gender = gender;
        this.address = address;
        this.email = email;
        this.phone = phone;
        this.dob = dob;
    }



    public long getnId() {
        return nId;
    }

    public void setnId(long nId) {
        this.nId = nId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPpNo() {
        return ppNo;
    }

    public void setPpNo(String ppNo) {
        this.ppNo = ppNo;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    @Override
    public String toString() {
        return "Passenger{" +
                "nId=" + nId +
                ", name='" + name + '\'' +
                ", ppNo='" + ppNo + '\'' +
                ", gender='" + gender + '\'' +
                ", address='" + address + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", dob=" + dob +
                '}';
    }

    public void showPassengerInfo(){
        System.out.println(
                "nAME=" + this.name + ", PPNo=" + ppNo
                + ", Nid=" + nId + ", address=" + address
                + ", email=" + email + ", phone=" + phone
                        + "DoB=" + dob
        );

    }
    public void showPassengerInfo(String str){
        System.out.println(
                " NameE=" + this.name + str + " PPNo=" + ppNo + str
                        + " Nid=" + nId + str + " address=" + address + str
                        + " email=" + email + str + " phone=" + phone + str
                        + "DoB=" + dob
        );

    }

}
