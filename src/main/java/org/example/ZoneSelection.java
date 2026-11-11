package org.example;

public class ZoneSelection {

    public enum ZoneType {
        HUNGER,       // Натощак
        NOT_HUNGER,   // После еды
        CRITICAL      // Критическая
    }

    private static ZoneType getZoneType(double G,PatientParameters pp) {
        if (G < pp.getG0()) {
            return ZoneType.HUNGER;
        }
        else if(pp.getG0()<=G && G<pp.getGCritical()){
            return  ZoneType.NOT_HUNGER;
        }
        else{
            return  ZoneType.CRITICAL;
        }

    }
    public static ZoneType getCurrentZone(double G, PatientParameters pp) {
        return getZoneType(G, pp);
    }

    private final InsulinGlucoseZoneFirst zone1 = new InsulinGlucoseZoneFirst();
    private final InsulinGlucoseZoneSecond zone2 = new InsulinGlucoseZoneSecond();
    private final InsulinGlucoseZoneThird zone3 = new InsulinGlucoseZoneThird();
    public InsulinGlucoseZoneFirst getZone1() {
        return zone1; }
    public InsulinGlucoseZoneSecond getZone2() {
        return zone2; }
    public InsulinGlucoseZoneThird getZone3() {
        return zone3; }



}

