package org.example;

public interface GlucoseZone {
    double dI_dt(double I, double G, PatientParameters pp);
    double dG_dt(double I, double G, double S, PatientParameters pp);
}
