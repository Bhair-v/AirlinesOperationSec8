package user;

import utility.AviationClock;
import utility.AviationCompus;

public class Pilot extends User{
    public void configureAutoPilot(){
        //....
        AviationCompus cmp = new AviationCompus();
        float angleOfAttack = cmp.getAngleOfAttack();
        AviationClock clk = new AviationClock();
        clk.setReminder();
        clk.method2OfClock();
        ///....
    }

    @Override
    public void showUserInfo(){
        System.out.println("This is the info pf Pilot with instance ID: "+ this.hashCode());
    }

    /*
    @Override
    public void changePassword(String pw, String newPW, String confirmedPw){
        // send OTP to email
    }

     */

}
