package cse213.airlinesoperationsec8;

import user.User;

import java.time.LocalDate;

public class Passenger extends User {

    private String ppNo;
    private int frequentFlyerNo;
    private static int totalRegisteredPassengerCount = 0;



    public static int getTotalRegisteredPassengerCount() {
        return totalRegisteredPassengerCount;
    }


    public int getFrequentFlyerNo() {
        return frequentFlyerNo;
    }

    public void setFrequentFlyerNo(int frequentFlyerNo) {
        this.frequentFlyerNo = frequentFlyerNo;
    }

    public static void setTotalRegisteredPassengerCount(int totalRegisteredPassengerCount) {
        Passenger.totalRegisteredPassengerCount = totalRegisteredPassengerCount;
    }

    public Passenger() {
        super();
        ppNo =  "TBA";

    }

    public Passenger(long nId, String name, String ppNo, String gender, String address, String email, String phone, LocalDate dob, int frequentFlyerNo) {
        //public User(long nId, String gender, LocalDate dob, String name, String address, String email, String phone) {
        super(nId, gender, dob, name, address, email, phone);
        this.ppNo = ppNo;
        this.frequentFlyerNo = frequentFlyerNo;
        totalRegisteredPassengerCount++;
    }




    @Override
    public String toString() {
        return
                "nId=" + nId +
                ", name='" + name + '\'' +
                ", ppNo='" + ppNo + '\'' +
                ", gender='" + gender + '\'' +
                ", address='" + address + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", frequentFlyerNo=" + frequentFlyerNo + '\'';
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

    @Override
    public void showUserInfo(){
        System.out.println("This is the info pf Passenger with instance ID: "+ this.hashCode());
    }
}
