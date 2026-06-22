package za.co.wethinkcode.model;

public class Minibus extends LightVehicle{

    public static final double TOLL_FEE = 45.00;

    // TODO: declare private field(s)
    private final String taxiAssociation;

    // TODO: implement constructor

    public Minibus(String licensePlate, String ownerName, String color, String province, String eTagId, String taxiAssociation) {
        super(licensePlate, ownerName, color, province, eTagId);
        this.taxiAssociation = taxiAssociation;
    }


    // TODO: implement getter for taxiAssociation

    public String getTaxiAssociation() {
        return this.taxiAssociation;
    }


    // TODO: override getTollFee()
    @Override
    public double getTollFee(){
        return TOLL_FEE;
    }

    // TODO: override getLaneAccess()
    @Override
    public String getLaneAccess(){
        return "Cash lane only";
    }

    // TODO: override getVehicleClass()
    @Override
    public String getVehicleClass(){
        return "Minibus Taxi";
    }

    // TODO: override toString()
    @Override
    public String toString(){
        return getVehicleClass() + getTaxiAssociation();
    }
}
