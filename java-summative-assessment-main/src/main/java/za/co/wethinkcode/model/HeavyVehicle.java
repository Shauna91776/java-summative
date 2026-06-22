package za.co.wethinkcode.model;

public abstract class HeavyVehicle extends Vehicle {

    // TODO: declare private fields
    private final String operatorId;
    public int axleCount;

    // TODO: implement constructor (call super())

    public HeavyVehicle(String licensePlate, String ownerName, String color, String province,
                        String operatorId, int axleCount) {
        super(licensePlate, ownerName, color, province);
        this.operatorId = operatorId;
        this.axleCount = axleCount;
    }


    // TODO: implement getter for operatorId (no setter)

    public String getOperatorId() {
        return this.operatorId;
    }


    // TODO: implement getAxleCount() and updateAxleCount(int)

    public int getAxleCount() {
        return this.axleCount;
    }

    public void updateAxleCount(int axleCount) {
        if (axleCount < 2) throw new IllegalArgumentException();
        this.axleCount = axleCount;
    }


    // TODO: override toString()
    @Override
    public String toString(){
        return super.toString() + getOperatorId() + getAxleCount();
    }

    /**
     * Returns the toll rate in Rands for this vehicle type.
     *
     * @return toll rate
     */
//    TODO: declare getTollRate()
    public abstract double getTollRate();

    /**
     * Returns a description of the freight or transport class.
     * Example: "General and bulk freight"
     *
     * @return freight class description
     */
//    TODO: declare getFreightClass()
    public abstract String getFreightClass();
}
