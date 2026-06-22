package za.co.wethinkcode;

import za.co.wethinkcode.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LightVehicleTest {

    private Motorcycle motorcycle;
    private Car        car;
    private Minibus    minibus;

    @BeforeEach
    void setUp() {
        motorcycle = new Motorcycle("ABC 123 GP", "Sipho Dlamini", "Red",    "Gauteng", "ET001");
        car        = new Car("DEF 456 GP",        "Nomsa Khumalo", "White",  "Gauteng", "ET002");
        minibus    = new Minibus("GHI 789 GP",    "Thabo Nkosi",   "Yellow", "Gauteng", "ET003", "SANTACO");
    }

    @Test
    void lightVehicleDefaultsActiveToTrue() {
        assertTrue(motorcycle.isActive(), "Motorcycle should default to active");
        assertTrue(car.isActive(),        "Car should default to active");
        assertTrue(minibus.isActive(),    "Minibus should default to active");
    }

    @Test
    void setActiveUpdatesValue() {
        motorcycle.setActive(false);
        assertFalse(motorcycle.isActive());
        motorcycle.setActive(true);
        assertTrue(motorcycle.isActive());
    }

    @Test
    void eTagIdReturnsCorrectId() {
        assertEquals("ET001", motorcycle.getETagId());
        assertEquals("ET002", car.getETagId());
        assertEquals("ET003", minibus.getETagId());
    }

    @Test
    void lightVehicleIsSubclassOfVehicle() {
        assertInstanceOf(Vehicle.class, motorcycle);
        assertInstanceOf(Vehicle.class, car);
        assertInstanceOf(Vehicle.class, minibus);
    }

    @Test
    void motorcycleTollFeeCorrect() {
        assertEquals(Motorcycle.TOLL_FEE, motorcycle.getTollFee(), 0.001);
    }

    @Test
    void motorcycleLaneAccessCorrect() {
        assertEquals("e-Tag lane and cash lane", motorcycle.getLaneAccess());
    }

    @Test
    void motorcycleVehicleClassCorrect() {
        assertEquals("Motorcycle", motorcycle.getVehicleClass());
    }

    @Test
    void motorcycleToStringContainsVehicleClass() {
        assertTrue(motorcycle.toString().contains("Motorcycle"),
                "Motorcycle toString() should mention the vehicle class");
    }

    @Test
    void carTollFeeCorrect() {
        assertEquals(Car.TOLL_FEE, car.getTollFee(), 0.001);
    }

    @Test
    void carLaneAccessCorrect() {
        assertEquals("e-Tag lane and cash lane", car.getLaneAccess());
    }

    @Test
    void carVehicleClassCorrect() {
        assertEquals("Private Car", car.getVehicleClass());
    }

    @Test
    void carDefaultsDiscountAppliedFalse() {
        assertFalse(car.isDiscountApplied(),
                "discountApplied should default to false");
    }

    @Test
    void carApplyDiscountUpdatesValue() {
        car.applyDiscount(true);
        assertTrue(car.isDiscountApplied());
    }

    @Test
    void carToStringContainsVehicleClass() {
        assertTrue(car.toString().contains("Private Car"),
                "Car toString() should mention the vehicle class");
    }

    @Test
    void minibusTollFeeCorrect() {
        assertEquals(Minibus.TOLL_FEE, minibus.getTollFee(), 0.001);
    }

    @Test
    void minibusLaneAccessCorrect() {
        assertEquals("Cash lane only", minibus.getLaneAccess());
    }

    @Test
    void minibusVehicleClassCorrect() {
        assertEquals("Minibus Taxi", minibus.getVehicleClass());
    }

    @Test
    void minibusTaxiAssociationCorrect() {
        assertEquals("SANTACO", minibus.getTaxiAssociation());
    }

    @Test
    void minibusToStringContainsTaxiAssociation() {
        assertTrue(minibus.toString().contains("SANTACO"),
                "Minibus toString() should include the taxi association");
    }

    @Test
    void tollFeesAreDistinctAcrossTypes() {
        assertNotEquals(Motorcycle.TOLL_FEE, Car.TOLL_FEE);
        assertNotEquals(Motorcycle.TOLL_FEE, Minibus.TOLL_FEE);
        assertNotEquals(Car.TOLL_FEE,        Minibus.TOLL_FEE);
    }
}
