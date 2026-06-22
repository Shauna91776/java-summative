//package za.co.wethinkcode.service;
//
//import za.co.wethinkcode.model.HeavyVehicle;
//import za.co.wethinkcode.model.LightVehicle;
//
//import java.util.*;
//
//public class TollPlaza {
//
//    // TODO: declare private fields
//    private final String plazaName;
//    private List<LightVehicle> lightVehicles;
//    private List<HeavyVehicle> heavyVehicles;
//
//    // TODO: implement constructor
//
//    public TollPlaza(String plazaName) {
//        this.plazaName = plazaName;
//        this.lightVehicles = new ArrayList<>();
//        this.heavyVehicles = new ArrayList<>();
//    }
//
//
//    // TODO: implement light vehicle management methods
//
//    public List<LightVehicle> addLightVehicle(LightVehicle lightVehicle) {
//         this.lightVehicles.add(lightVehicle);
//         return this.lightVehicles;
//    }
//
//    public List<LightVehicle> findLightVehicle(String eTagId){
//        for (int x = 0; x < lightVehicles.size(); x++){
//            if ((lightVehicles.get(x).getETagId()).equals(eTagId)){
//                return lightVehicles.get(x);
//            }
//            return null;
//        }
//    }
//
//    public List<LightVehicle> removeLightVehicle(String eTagId) {
//       for (int x= 0; x < lightVehicles.size(); x++){
//           if ((lightVehicles.get(x).getETagId()).equals(eTagId)){
//               lightVehicles.remove(lightVehicles.get(x));
//           }
//           throw new IllegalArgumentException();
//       }
//       return lightVehicles;
//    }
//
//    public List<LightVehicle> getLightVehicles() {
//        return Collections.unmodifiableList(lightVehicles);
//    }
//
//    public List<LightVehicle> getActiveLightVehicles() {
//        List<LightVehicle> newList = new ArrayList<>();
//        for (int x = 0; x < lightVehicles.size(); x++){
//            if (lightVehicles.get(x).isActive()){
//                newList.add(lightVehicles.get(x));
//            }
//        }
//        return newList;
//    }
//
//    // TODO: implement heavy vehicle management methods
//    public List<HeavyVehicle> addHeavyVehicle(HeavyVehicle heavyVehicle) {
//        this.heavyVehicles.add(heavyVehicle);
//        return this.heavyVehicles;
//    }
//    public List<LightVehicle> findHeavyVehicle(String operatorId){
//        for (int x = 0; x < heavyVehicles.size(); x++){
//            if ((heavyVehicles.get(x).getOperatorId()).equals(operatorId)){
//                 heavyVehicles.get(x);
//            }
//        }
//        return null;
//    }
//
//    public List<LightVehicle> getHeavyVehicles() {
//        return Collections.unmodifiableList(heavyVehicles);
//    }
//
//    // TODO: implement getTotalTollRevenue()
//    public List<LightVehicle> getTotalTollRevenue(){
//        return;
//
//    }
//
//    // TODO: implement getTotalHeavyVehicleRevenue()
//    public List<LightVehicle> getTotalHeavyVehicleRevenue(){
//        return;
//
//    }
//
//    // TODO: implement printAllVehicleClasses()
//    public List<LightVehicle> printAllVehicleClasses(){
//        return;
//
//    }
//
//    // TODO: implement getPlazaName()
//    public String getPlazaName() {
//        return this.plazaName;
//    }
//}
