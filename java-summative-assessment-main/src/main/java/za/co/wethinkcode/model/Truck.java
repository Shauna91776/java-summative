package za.co.wethinkcode.model;

public class Truck extends HeavyVehicle {

    public static final double BASE_RATE     = 120.00;
    public static final double RATE_PER_AXLE = 30.00;

    // TODO: declare private field(s)
    private String freightType;
    private final String permitNumber;

    // TODO: implement constructor

    public Truck(String licensePlate, String ownerName, String color, String province, String operatorId,
                 int axleCount, String permitNumber, String freightType) {
        super(licensePlate, ownerName, color, province, operatorId, axleCount);
        this.permitNumber = permitNumber;
        this.freightType = freightType;
    }

    // TODO: implement getFreightType() and updateFreightType(String)

    public String getFreightType() {
        return this.freightType;
    }

    public void updateFreightType(String freightType) {
        this.freightType = freightType;
    }


    // TODO: implement getter for permitNumber

    public String getPermitNumber() {
        return this.permitNumber;
    }

    // TODO: override getTollRate()
    @Override
    public double getTollRate(){
        return BASE_RATE + (axleCount * RATE_PER_AXLE);
    }

    // TODO: override getFreightClass()
    @Override
    public String getFreightClass(){
        return "General and bulk freight";
    }

    // TODO: override getVehicleClass()
    @Override
    public String getVehicleClass(){
        return "Truck (" + getFreightType() + ")";
    }

    // TODO: override toString()
    @Override
    public String toString(){
        return getFreightType() + super.getOperatorId() + getPermitNumber();
    }
}
