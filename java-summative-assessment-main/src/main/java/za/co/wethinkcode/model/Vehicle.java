package za.co.wethinkcode.model;

/**
 * Abstract base class representing any vehicle registered at the toll plaza.
 *
 * <p>TODO: Implement this abstract class with proper encapsulation.
 *
 * <p>Requirements:
 * <ul>
 *   <li>Fields (all private):
 *     <ul>
 *       <li>licensePlate (String) – immutable after construction</li>
 *       <li>ownerName    (String) – immutable after construction</li>
 *       <li>color        (String) – mutable</li>
 *       <li>province     (String) – mutable</li>
 *     </ul>
 *   </li>
 *   <li>Constructor: accepts licensePlate, ownerName, color, province</li>
 *   <li>Getters for all four fields; NO setters for licensePlate or ownerName</li>
 *   <li>Setters for color and province</li>
 *   <li>getFullId() – returns ownerName + " [" + licensePlate + "]"</li>
 *   <li>toString() – returns a readable summary including owner name and license plate</li>
 *   <li>Abstract method: getVehicleClass() – every subclass must describe its vehicle class</li>
 * </ul>
 */
public abstract class Vehicle {

    // TODO: declare private fields
    private final String licensePlate;
    private final String ownerName;
    private String color;
    private String province;


    // TODO: implement constructor

    public Vehicle(String licensePlate, String ownerName, String color, String province) {
        this.licensePlate = licensePlate;
        this.ownerName = ownerName;
        this.color = color;
        this.province = province;
    }


    // TODO: implement getters (no setters for licensePlate / ownerName)

    public String getLicensePlate() {
        return this.licensePlate;
    }

    public String getOwnerName() {
        return this.ownerName;
    }

    public String getColor() {
        return this.color;
    }

    public String getProvince() {
        return this.province;
    }

    // TODO: implement updateColor(String) and updateProvince(String)

    public void updateColor(String color) {
        this.color = color;
    }

    public void updateProvince(String province) {
        this.province = province;
    }


    // TODO: implement getFullId()
    public String getFullId(){
        return getOwnerName() + " [" + getLicensePlate() + "]";
    }

    // TODO: override toString()
    @Override
    public String toString(){
        return getFullId();
    }

    /**
     * Returns a short description of this vehicle's class.
     * Example return values: "Motorcycle", "Private Car", "Truck (Steel)"
     *
     * @return vehicle class description
     */
    public abstract String getVehicleClass();
}
