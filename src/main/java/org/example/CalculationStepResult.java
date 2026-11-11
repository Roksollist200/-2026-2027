package org.example;


public class CalculationStepResult {
    private final double I;
    private final double G;

    public CalculationStepResult(double I, double G) {
        this.I = I;
        this.G = G;
    }

    public double getI() {
        return I;
    }

    public double getG() {
        return G;
    }

    public static CalculationStepResult calculateForZone(
            GlucoseZone zone,
            double I,
            double G,
            double S,
            PatientParameters pp) {

        return new CalculationStepResult(
                zone.dI_dt(I, G, pp),
                zone.dG_dt(I, G, S, pp)
        );
    }

    public static CalculationStepResult calculateStep(double I, double G, double S, PatientParameters pp, ZoneSelection zonesContainer) {
        ZoneSelection.ZoneType zone = ZoneSelection.getCurrentZone(G, pp);
        switch (zone) {
            case HUNGER:
                return calculateForZone(zonesContainer.getZone1(), I, G, S, pp);
            case NOT_HUNGER:
                return calculateForZone(zonesContainer.getZone2(), I, G, S, pp);
            case CRITICAL:
                return calculateForZone(zonesContainer.getZone3(), I, G, S, pp);
            default:
                throw new IllegalStateException("Неизвестная зона");
        }

    }
}
