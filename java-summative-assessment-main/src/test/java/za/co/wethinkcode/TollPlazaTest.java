//package za.co.wethinkcode;
//
//import za.co.wethinkcode.model.*;
//import za.co.wethinkcode.service.TollPlaza;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class TollPlazaTest {
//
//    private TollPlaza  plaza;
//    private Motorcycle motorcycle;
//    private Car        car;
//    private Minibus    minibus;
//    private Truck      truck;
//    private Bus        bus;
//
//    @BeforeEach
//    void setUp() {
//        plaza      = new TollPlaza("N1 Grasmere");
//        motorcycle = new Motorcycle("ABC 123 GP", "Sipho Dlamini",     "Red",    "Gauteng", "ET001");
//        car        = new Car("DEF 456 GP",        "Nomsa Khumalo",     "White",  "Gauteng", "ET002");
//        minibus    = new Minibus("GHI 789 GP",    "Thabo Nkosi",       "Yellow", "Gauteng", "ET003", "SANTACO");
//        truck      = new Truck("JKL 012 GP",      "Mike van der Berg", "Blue",   "Gauteng", "OP001", 4, "Steel", "HVP-2024");
//        bus        = new Bus("MNO 345 GP",        "City Transport",    "Orange", "Gauteng", "OP002", 2, "Route 8");
//    }
//
//    @Test
//    void plazaNameReturnsCorrectName() {
//        assertEquals("N1 Grasmere", plaza.getPlazaName());
//    }
//
//    @Test
//    void addLightVehicleIncreasesCount() {
//        plaza.addLightVehicle(motorcycle);
//        assertEquals(1, plaza.getLightVehicles().size());
//    }
//
//    @Test
//    void lightVehiclesReturnsUnmodifiableView() {
//        plaza.addLightVehicle(motorcycle);
//        assertThrows(UnsupportedOperationException.class,
//                () -> plaza.getLightVehicles().add(car),
//                "getLightVehicles() should return an unmodifiable list");
//    }
//
//    @Test
//    void findLightVehicleReturnsCorrectVehicle() {
//        plaza.addLightVehicle(motorcycle);
//        plaza.addLightVehicle(car);
//        LightVehicle found = plaza.findLightVehicle("ET001");
//        assertNotNull(found);
//        assertEquals("Sipho Dlamini", found.getOwnerName());
//    }
//
//    @Test
//    void findLightVehicleReturnsNullForUnknownId() {
//        assertNull(plaza.findLightVehicle("UNKNOWN"),
//                "findLightVehicle() should return null for an unknown ID");
//    }
//
//    @Test
//    void removeLightVehicleDecreasesCount() {
//        plaza.addLightVehicle(motorcycle);
//        plaza.addLightVehicle(car);
//        plaza.removeLightVehicle("ET001");
//        assertEquals(1, plaza.getLightVehicles().size());
//    }
//
//    @Test
//    void removeLightVehicleThrowsForUnknownId() {
//        assertThrows(IllegalArgumentException.class,
//                () -> plaza.removeLightVehicle("UNKNOWN"));
//    }
//
//    @Test
//    void getActiveLightVehiclesReturnsOnlyActiveVehicles() {
//        plaza.addLightVehicle(motorcycle);
//        plaza.addLightVehicle(car);
//        car.setActive(false);
//        assertEquals(1, plaza.getActiveLightVehicles().size());
//        assertEquals("ET001", plaza.getActiveLightVehicles().get(0).getETagId());
//    }
//
//    @Test
//    void getActiveLightVehiclesReturnsAllWhenAllActive() {
//        plaza.addLightVehicle(motorcycle);
//        plaza.addLightVehicle(car);
//        plaza.addLightVehicle(minibus);
//        assertEquals(3, plaza.getActiveLightVehicles().size());
//    }
//
//    @Test
//    void addHeavyVehicleIncreasesCount() {
//        plaza.addHeavyVehicle(truck);
//        assertEquals(1, plaza.getHeavyVehicles().size());
//    }
//
//    @Test
//    void heavyVehiclesReturnsUnmodifiableView() {
//        plaza.addHeavyVehicle(truck);
//        assertThrows(UnsupportedOperationException.class,
//                () -> plaza.getHeavyVehicles().add(bus),
//                "getHeavyVehicles() should return an unmodifiable list");
//    }
//
//    @Test
//    void findHeavyVehicleReturnsCorrectVehicle() {
//        plaza.addHeavyVehicle(truck);
//        plaza.addHeavyVehicle(bus);
//        HeavyVehicle found = plaza.findHeavyVehicle("OP002");
//        assertNotNull(found);
//        assertEquals("City Transport", found.getOwnerName());
//    }
//
//    @Test
//    void findHeavyVehicleReturnsNullForUnknownId() {
//        assertNull(plaza.findHeavyVehicle("UNKNOWN"),
//                "findHeavyVehicle() should return null for an unknown ID");
//    }
//
//    @Test
//    void getTotalTollRevenueSumsActiveLightVehicleFees() {
//        plaza.addLightVehicle(motorcycle);
//        plaza.addLightVehicle(car);
//        plaza.addLightVehicle(minibus);
//        double expected = Motorcycle.TOLL_FEE + Car.TOLL_FEE + Minibus.TOLL_FEE;
//        assertEquals(expected, plaza.getTotalTollRevenue(), 0.001);
//    }
//
//    @Test
//    void getTotalTollRevenueExcludesInactiveLightVehicles() {
//        plaza.addLightVehicle(motorcycle);
//        plaza.addLightVehicle(car);
//        car.setActive(false);
//        assertEquals(Motorcycle.TOLL_FEE, plaza.getTotalTollRevenue(), 0.001,
//                "Inactive vehicles should not be included in revenue");
//    }
//
//    @Test
//    void getTotalTollRevenueIsZeroWithNoVehicles() {
//        assertEquals(0.0, plaza.getTotalTollRevenue(), 0.001);
//    }
//
//    @Test
//    void getTotalHeavyVehicleRevenueSumsAllRates() {
//        plaza.addHeavyVehicle(truck);
//        plaza.addHeavyVehicle(bus);
//        double expected = truck.getTollRate() + bus.getTollRate();
//        assertEquals(expected, plaza.getTotalHeavyVehicleRevenue(), 0.001);
//    }
//
//    @Test
//    void getTotalHeavyVehicleRevenueIsZeroWithNoVehicles() {
//        assertEquals(0.0, plaza.getTotalHeavyVehicleRevenue(), 0.001);
//    }
//
//    @Test
//    void printAllVehicleClassesDoesNotThrow() {
//        plaza.addLightVehicle(motorcycle);
//        plaza.addLightVehicle(car);
//        plaza.addHeavyVehicle(truck);
//        assertDoesNotThrow(() -> plaza.printAllVehicleClasses(),
//                "printAllVehicleClasses() should not throw for any combination of Vehicle types");
//    }
//}
