package za.co.wethinkcode.model;

public abstract class LightVehicle extends Vehicle {

    // TODO: declare private fields
    private final String eTagId;
    private boolean active;

    // TODO: implement constructor (call super())

    public LightVehicle(String licensePlate, String ownerName, String color, String province,
                        String eTagId) {
        super(licensePlate, ownerName, color, province);
        this.eTagId = eTagId;
        this.active = true;
    }


    // TODO: implement getter for eTagId

    public String getETagId() {
        return this.eTagId;
    }


    // TODO: implement isActive() and setActive(boolean)

    public boolean isActive() {
        return this.active;
    }

    public boolean setActive(boolean active){
        return this.active = active;
    }


    // TODO: override toString()
    @Override
    public String toString(){
        return super.toString() + getETagId() + isActive();
    }

    /**
     * Returns the toll fee in Rands for this vehicle type.
     *
     * @return toll fee
     */
//    TODO: declare getTollFee()
    public abstract double getTollFee();

    /**
     * Returns a description of the lanes this vehicle may use.
     * Example: "e-Tag lane and cash lane"
     *
     * @return lane access description
     */
//    TODO: declare getLaneAccess()
    public abstract String getLaneAccess();
}
