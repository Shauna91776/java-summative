package za.co.wethinkcode.model;

public class Car extends LightVehicle {

    public static final double TOLL_FEE = 30.00;

    // TODO: declare private field(s)
    private boolean discountApplied;

    // TODO: implement constructor

    public Car(String licensePlate, String ownerName, String color, String province, String eTagId) {
        super(licensePlate, ownerName, color, province, eTagId);
        this.discountApplied = false;
    }


    // TODO: implement isDiscountApplied() and applyDiscount(boolean)

    public boolean isDiscountApplied() {
        return this.discountApplied;
    }

    public void applyDiscount(boolean discountApplied) {
        this.discountApplied = discountApplied;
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
        return "Private Car";
    }

    // TODO: override toString()
    @Override
    public String toString(){
        return getVehicleClass() + isDiscountApplied();
    }
}
