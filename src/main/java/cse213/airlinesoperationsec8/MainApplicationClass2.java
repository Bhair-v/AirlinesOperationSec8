package cse213.airlinesoperationsec8;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import nonuser.Aircraft;
import user.Pilot;
import user.User;
import utility.AppendableObjectOutputStream;

import java.io.*;
import java.util.ArrayList;

public class MainApplicationClass2 extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApplicationClass2.class.getResource("CreateNewPassengerView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();

        //User u1 = new User();
        User u2 = new Passenger();

        //System.out.println(u1.toString());
        //System.out.println(u2);

        Passenger p1 = new Passenger(), p2,p3;
        System.out.println(p1.toString());

        p2 = new Passenger();	//s2 has hashcode-2
        p3 = p1;		        //s3 has hashcode-1
        System.out.println("P1.toString = " + p1.toString());
        System.out.println("p2.toString = " + p2.toString());
        System.out.println("p3.toString = " + p3.toString());

        Pilot pilot1 = new Pilot(), pilot2 = new Pilot();

        ArrayList<User> userList = new ArrayList<User>();
        userList.add(p1); userList.add(p2); userList.add(p3);
        userList.add(pilot1);
        userList.add(pilot2);

        for(User u : userList){
            u.showUserInfo();
        }

        FileOutputStream fos = null;
        ObjectOutputStream oos = null;

        try {
            Aircraft a1 = new Aircraft("Airbus A320 Neo", 12345678, 190);
            Aircraft a2 = new Aircraft("Boeing 777 300ER", 23456789, 280);
            Aircraft a3 = new Aircraft("Boeing 737 800 NG", 22226789, 270);

            //Writing to text file
            FileChooser fc = new FileChooser();
            /*
            //File f1 = fc.showOpenDialog(null);
            //File[] files = fc.showOpenMultipleDialog(null);
            for(File f: files){
                fis = new FileInputStream(f);
                ois = new ObjectInputStream(fis);
                while(...){
                    read objects from ith file represented by f
                }
            }
            */

            File theTextFile = fc.showSaveDialog(null);
            if(theTextFile != null) {

                //FileWriter fw = new FileWriter("Aircraft.txt",true);
                FileWriter fw = new FileWriter(theTextFile, true);
                fw.write(a1.toString("Without Prompt"));
                fw.write(a2.toString("Without Prompt"));
                fw.write(a3.toString("Without Prompt"));
                fw.close();
            }


            //Writing to binary file using Object Stream
            File f = new File("AircraftObjects.bin");


            if(f.exists()){
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            }
            else{
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            //oos.writeObject(a1);
            oos.writeObject(a2);
            oos.writeObject(a3);
            oos.writeObject(
                    new Aircraft("ATR 650", 33334444, 45)
            );
            oos.close();

            //Writing to binary file using Data Stream
            File file2 = new File("AircraftData.bin");
            FileOutputStream fos2 = new FileOutputStream("AircraftData.bin");
            DataOutputStream dos = new DataOutputStream(fos2);
            dos.writeUTF(a1.getModel());
            dos.writeInt(a1.getRegNo());
            dos.writeInt(a1.getNopOfSeats());
            dos.writeUTF(a2.getModel());
            dos.writeInt(a2.getRegNo());
            dos.writeInt(a2.getNopOfSeats());
            //dos.writeUTF(a3.getModel());
            //dos.writeInt(a3.getRegNo());
            //dos.writeInt(a3.getNopOfSeats());
            dos.close();

            /*
            FileInputStream fis2 = new FileInputStream("AircraftData.bin");
            DataInputStream dis = new DataInputStream(fis2);
            System.out.println("a1.model = " + dis.readUTF());
            System.out.println("a1.regNo = " + dis.readInt());
            System.out.println("a1.noOfSeats = " + dis.readInt());
            System.out.println();
            System.out.println("a2.model = " + dis.readUTF());
            System.out.println("a2.regNo = " + dis.readInt());
            System.out.println("a2.noOfSeats = " + dis.readInt());
            System.out.println();
            System.out.println("a3.model = " + dis.readUTF());
            System.out.println("a3.regNo = " + dis.readInt());
            System.out.println("a3.noOfSeats = " + dis.readInt());
            dis.close();

             */

        }
        catch(Exception e){
            //
        }

    }

    public static void main(String[] args) {

        launch();


        //writing objects to binary file


    }
}