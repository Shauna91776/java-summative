package za.co.wethinkcode.model;

public class Motorcycle extends LightVehicle {

    public static final double TOLL_FEE = 15.00;

    // TODO: implement constructor

    public Motorcycle(String licensePlate, String ownerName, String color, String province, String eTagId) {
        super(licensePlate, ownerName, color, province, eTagId);
    }


    // TODO: override getTollFee()
    @Override
    public double getTollFee(){
        return TOLL_FEE;
    }

    // TODO: override getLaneAccess()
    @Override
    public String getLaneAccess(){
        return "e-Tag lane and cash lane";
    }

    // TODO: override getVehicleClass()
    @Override
    public String getVehicleClass(){
        return "Motorcycle";
    }

    // TODO: override toString()
    @Override
    public String toString(){
        return super.toString() + getVehicleClass();
    }
}
