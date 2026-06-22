package za.co.wethinkcode.model;

public class Bus extends HeavyVehicle {

    public static final double FLAT_RATE = 80.00;

    // TODO: declare private field(s)
    private String route;

    // TODO: implement constructor

    public Bus(String licensePlate, String ownerName, String color, String province, String operatorId,
               int axleCount, String route) {
        super(licensePlate, ownerName, color, province, operatorId, axleCount);
        this.route = route;
    }


    // TODO: implement getRoute() and updateRoute(String)

    public String getRoute() {
        return this.route;
    }

    public void updateRoute(String route) {
        this.route = route;
    }


    // TODO: override getTollRate()
    @Override
    public double getTollRate(){
        return FLAT_RATE;
    }

    // TODO: override getFreightClass()
    @Override
    public String getFreightClass(){
        return "Passenger transport";
    }

    // TODO: override getVehicleClass()
    @Override
    public String getVehicleClass(){
        return "Bus (" + getRoute() + ")";
    }

    // TODO: override toString()
    @Override
    public String toString(){
        return getRoute() + getTollRate() + getFreightClass() + getVehicleClass();
    }
}
