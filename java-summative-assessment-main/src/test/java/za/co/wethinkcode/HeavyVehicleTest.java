package za.co.wethinkcode;

import za.co.wethinkcode.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HeavyVehicleTest {

    private Truck truck;
    private Bus   bus;

    @BeforeEach
    void setUp() {
        truck = new Truck("JKL 012 GP", "Mike van der Berg", "Blue",   "Gauteng", "OP001", 4, "Steel",   "HVP-2024");
        bus   = new Bus("MNO 345 GP",   "City Transport",    "Orange", "Gauteng", "OP002", 2, "Route 8");
    }

    @Test
    void heavyVehicleIsSubclassOfVehicle() {
        assertInstanceOf(Vehicle.class, truck);
        assertInstanceOf(Vehicle.class, bus);
    }

    @Test
    void operatorIdReturnsCorrectId() {
        assertEquals("OP001", truck.getOperatorId());
        assertEquals("OP002", bus.getOperatorId());
    }

    @Test
    void axleCountReturnsCorrectValue() {
        assertEquals(4, truck.getAxleCount());
        assertEquals(2, bus.getAxleCount());
    }

    @Test
    void updateAxleCountUpdatesValue() {
        truck.updateAxleCount(6);
        assertEquals(6, truck.getAxleCount());
    }

    @Test
    void updateAxleCountThrowsForBelowMinimum() {
        assertThrows(IllegalArgumentException.class,
                () -> truck.updateAxleCount(1),
                "axleCount must be at least 2");
    }

    @Test
    void updateAxleCountAllowsMinimum() {
        assertDoesNotThrow(() -> bus.updateAxleCount(2));
        assertEquals(2, bus.getAxleCount());
    }

    @Test
    void heavyVehicleToStringContainsOperatorId() {
        assertTrue(truck.toString().contains("OP001"),
                "HeavyVehicle toString() should include the operator ID");
    }

    @Test
    void truckIsSubclassOfHeavyVehicle() {
        assertInstanceOf(HeavyVehicle.class, truck);
    }

    @Test
    void truckTollRateIncludesAxleBonus() {
        double expected = Truck.BASE_RATE + (4 * Truck.RATE_PER_AXLE);
        assertEquals(expected, truck.getTollRate(), 0.001);
    }

    @Test
    void truckTollRateUpdatesWithAxleCount() {
        truck.updateAxleCount(6);
        double expected = Truck.BASE_RATE + (6 * Truck.RATE_PER_AXLE);
        assertEquals(expected, truck.getTollRate(), 0.001);
    }

    @Test
    void truckFreightClassCorrect() {
        assertEquals("General and bulk freight", truck.getFreightClass());
    }

    @Test
    void truckVehicleClassIncludesFreightType() {
        assertEquals("Truck (Steel)", truck.getVehicleClass());
    }

    @Test
    void truckFreightTypeCorrect() {
        assertEquals("Steel", truck.getFreightType());
    }

    @Test
    void truckUpdateFreightTypeUpdatesValue() {
        truck.updateFreightType("Timber");
        assertEquals("Timber", truck.getFreightType());
        assertEquals("Truck (Timber)", truck.getVehicleClass());
    }

    @Test
    void truckPermitNumberCorrect() {
        assertEquals("HVP-2024", truck.getPermitNumber());
    }

    @Test
    void truckToStringContainsFreightTypeAndPermitNumber() {
        String result = truck.toString();
        assertTrue(result.contains("Steel"),    "toString() should contain freight type");
        assertTrue(result.contains("HVP-2024"), "toString() should contain permit number");
    }

    @Test
    void busIsSubclassOfHeavyVehicle() {
        assertInstanceOf(HeavyVehicle.class, bus);
    }

    @Test
    void busTollRateIsFixed() {
        assertEquals(Bus.FLAT_RATE, bus.getTollRate(), 0.001);
    }

    @Test
    void busTollRateDoesNotChangeWithAxleCount() {
        bus.updateAxleCount(6);
        assertEquals(Bus.FLAT_RATE, bus.getTollRate(), 0.001,
                "Bus toll rate should be fixed regardless of axle count");
    }

    @Test
    void busFreightClassCorrect() {
        assertEquals("Passenger transport", bus.getFreightClass());
    }

    @Test
    void busVehicleClassIncludesRoute() {
        assertEquals("Bus (Route 8)", bus.getVehicleClass());
    }

    @Test
    void busRouteCorrect() {
        assertEquals("Route 8", bus.getRoute());
    }

    @Test
    void busUpdateRouteUpdatesValue() {
        bus.updateRoute("Route 12");
        assertEquals("Route 12", bus.getRoute());
        assertEquals("Bus (Route 12)", bus.getVehicleClass());
    }

    @Test
    void busToStringContainsRoute() {
        assertTrue(bus.toString().contains("Route 8"),
                "Bus toString() should mention the route");
    }

    @Test
    void tollRatesAreDifferentAcrossTypes() {
        assertNotEquals(truck.getTollRate(), bus.getTollRate());
    }
}
