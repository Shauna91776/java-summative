package za.co.wethinkcode;

import za.co.wethinkcode.model.Motorcycle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VehicleTest {

    private Motorcycle vehicle;

    @BeforeEach
    void setUp() {
        vehicle = new Motorcycle("ABC 123 GP", "Sipho Dlamini", "Red", "Gauteng", "ET001");
    }

    @Test
    void constructorSetsAllFields() {
        assertEquals("ABC 123 GP",    vehicle.getLicensePlate());
        assertEquals("Sipho Dlamini", vehicle.getOwnerName());
        assertEquals("Red",           vehicle.getColor());
        assertEquals("Gauteng",       vehicle.getProvince());
    }

    @Test
    void getFullIdReturnsCombinedValue() {
        assertEquals("Sipho Dlamini [ABC 123 GP]", vehicle.getFullId());
    }

    @Test
    void updateColorUpdatesValue() {
        vehicle.updateColor("Blue");
        assertEquals("Blue", vehicle.getColor());
    }

    @Test
    void updateProvinceUpdatesValue() {
        vehicle.updateProvince("Western Cape");
        assertEquals("Western Cape", vehicle.getProvince());
    }

    @Test
    void getVehicleClassIsImplementedByConcreteClass() {
        assertNotNull(vehicle.getVehicleClass(),
                "getVehicleClass() must return a non-null value");
        assertFalse(vehicle.getVehicleClass().isBlank(),
                "getVehicleClass() must return a non-empty string");
    }

    @Test
    void toStringContainsOwnerNameAndLicensePlate() {
        String result = vehicle.toString();
        assertTrue(result.contains("Sipho Dlamini"), "toString() should contain owner name");
        assertTrue(result.contains("ABC 123 GP"),    "toString() should contain license plate");
    }
}
