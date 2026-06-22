//package za.co.wethinkcode;
//
//import za.co.wethinkcode.model.*;
//import za.co.wethinkcode.service.TollPlaza;
//
//public class Main {
//
//    public static void main(String[] args) {
//
//        TollPlaza plaza = new TollPlaza("N1 Grasmere");
//
//        // Light vehicles
//        plaza.addLightVehicle(new Motorcycle("ABC 123 GP", "Sipho Dlamini",     "Red",    "Gauteng", "ET001"));
//        plaza.addLightVehicle(new Car("DEF 456 GP",        "Nomsa Khumalo",     "White",  "Gauteng", "ET002"));
//        plaza.addLightVehicle(new Minibus("GHI 789 GP",    "Thabo Nkosi",       "Yellow", "Gauteng", "ET003", "SANTACO"));
//
//        // Heavy vehicles
//        plaza.addHeavyVehicle(new Truck("JKL 012 GP", "Mike van der Berg", "Blue",   "Gauteng", "OP001", 4, "Steel",   "HVP-2024"));
//        plaza.addHeavyVehicle(new Bus("MNO 345 GP",   "City Transport",    "Orange", "Gauteng", "OP002", 2, "Route 8"));
//
//        System.out.println("=== " + plaza.getPlazaName() + " ===");
//        System.out.println("\n-- All Vehicle Classes --");
//        plaza.printAllVehicleClasses();
//
//        System.out.println("\nTotal toll revenue (light vehicles): R" + plaza.getTotalTollRevenue());
//        System.out.println("Total heavy vehicle revenue:         R" + plaza.getTotalHeavyVehicleRevenue());
//
//        System.out.println("\n-- Active Light Vehicles: " + plaza.getActiveLightVehicles().size() + " --");
//        for (LightVehicle v : plaza.getActiveLightVehicles()) {
//            System.out.println("  " + v.getFullId() + " | " + v.getVehicleClass() + " | R" + v.getTollFee());
//            System.out.println("  Lane access: " + v.getLaneAccess());
//        }
//    }
//}
