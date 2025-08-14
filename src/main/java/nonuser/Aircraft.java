package nonuser;

import java.io.Serializable;

public class Aircraft implements Serializable {
    private final String model;
    private final int regNo;
    private int nopOfSeats;
    //....


    public Aircraft(String model, int regNo, int nopOfSeats) {
        this.model = model;
        this.regNo = regNo;
        this.nopOfSeats = nopOfSeats;
    }

    public String getModel() {
        return model;
    }

    public int getNopOfSeats() {
        return nopOfSeats;
    }

    public void setNopOfSeats(int nopOfSeats) {
        this.nopOfSeats = nopOfSeats;
    }

    public int getRegNo() {
        return regNo;
    }

    @Override
    public String toString() {
        return "Aircraft{" +
                "model='" + model + '\'' +
                ", regNo=" + regNo +
                ", nopOfSeats=" + nopOfSeats +
                '}';
    }
    public String toString(String str) {
        return model + "," + regNo + "," + nopOfSeats + "\n";
    }
}
