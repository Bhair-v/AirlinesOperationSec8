package cse213.airlinesoperationsec8;

import javafx.scene.control.Label;
import nonuser.Aircraft;

import java.io.*;


public class ShowAPassengerInfoViewController
{
    @javafx.fxml.FXML
    private Label outputLabel;

    Passenger receivedPassenger;

    @javafx.fxml.FXML
    public void initialize() {
        FileInputStream fis1 = null, fis2=null;
        DataInputStream dis= null;
        ObjectInputStream ois = null;
        String str="";
            try {
                //Reading from binary file using Data Stream
                fis1 = new FileInputStream("AircraftData.bin");
                dis = new DataInputStream(fis1);
                str += "Content of AircraftData.bin file:\n";
                str += ( "Model:" + dis.readUTF() + ", " );
                str += ( "RegNo:" + dis.readInt() + ", " );
                str += ( "NoOfSeat:" + dis.readInt() + "\n" );
                str += ( "Model:" + dis.readUTF() + ", " );
                str += ( "RegNo:" + dis.readInt() + ", " );
                str += ( "NoOfSeat:" + dis.readInt() + "\n" );
                dis.close();

                //Reading from binary file using Object Stream
                fis2 = new FileInputStream("AircraftObjects.bin");
                ois = new ObjectInputStream(fis2);
                str += "\nContent of AircraftObjects.bin file:\n";
                Aircraft obj = null;
                while(true){
                    obj = (Aircraft)ois.readObject();
                    str += obj.toString() + "\n";
                }
                //outputLabel.setText(str);
                //ois.close();
            }
            catch(Exception e){
                try{
                    outputLabel.setText(str);
                    ois.close();
                }
                catch(Exception e2){
                    //
                }
            }

    }

    public void receivePassenger(Passenger p){
        outputLabel.setText(p.toString());
        receivedPassenger = p;
    }


}