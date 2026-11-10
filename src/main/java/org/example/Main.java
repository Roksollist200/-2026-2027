package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    enum ZoneType {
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

    /*public static void Euler(double I, double G, PatientParameters pp,List<Double> time, List<Double> glucose, List<Double> insulin){
        double dt = 0.0005;
        InsulinGlucoseZoneFirst  zone1 = new InsulinGlucoseZoneFirst();
        InsulinGlucoseZoneSecond zone2 = new InsulinGlucoseZoneSecond();
        InsulinGlucoseZoneThird  zone3 = new InsulinGlucoseZoneThird();
        int steps = 10000;
        for(int i = 0; i < steps; ++i){
            double dI = 0;
            double dG = 0;
            glucose.add(G);
            insulin.add(I);
            ZoneType zone = getZoneType(G, pp);
            time.add(i*dt);

            switch (zone){
                case HUNGER:
                    dI=zone1.dI_dt(I,G, 0.0, pp);
                    dG = zone1.dG_dt(I,G,0.0,pp);
                    break;
                case NOT_HUNGER:
                    dI = zone2.dI_dt(I,G,0.0,pp);
                    dG = zone2.dG_dt(I,G,0.0,pp);
                    break;
                case CRITICAL:
                    dI =zone3.dI_dt(I,G,0.0,pp);
                    dG =zone3.dG_dt(I,G,0.0,pp);
                    break;
            }
            glucose.add(G);
            insulin.add(I);
            time.add(i * dt);
            //I= I0+dI*dt
            //G = G0+dG*dt
            I += dI * dt;
            G += dG * dt;
            System.out.printf("Время: %.3f ч | Зона: %-10s | G = %.5f | I = %.5f%n",
                    i * dt, zone, G, I);
        }

    }

     */
    public static void RungeKutta(double I, double G, PatientParameters pp, List<Double> time, List<Double> glucose, List<Double> insulin) {
        double dt = 0.005;
        double steps = 5000;
        InsulinGlucoseZoneFirst zone1 = new InsulinGlucoseZoneFirst();
        InsulinGlucoseZoneSecond zone2 = new InsulinGlucoseZoneSecond();
        InsulinGlucoseZoneThird zone3 = new InsulinGlucoseZoneThird();
        for (int i = 0; i < steps; i++) {
            time.add(i * dt);
            glucose.add(G);
            insulin.add(I);
            double dI_start = 0.0;
            double dG_start = 0.0;
            ZoneType zone = getZoneType(G,pp);
            switch (zone){
                case HUNGER:
                    dI_start =zone1.dI_dt(I,G,0.0,pp);
                    dG_start=zone1.dG_dt(I,G,0.0,pp);
                    break;
                case NOT_HUNGER:
                    dI_start = zone2.dI_dt(I,G,0.0,pp);
                    dG_start=zone2.dG_dt(I,G,0.0,pp);
                    break;
                case CRITICAL:
                    dI_start = zone3.dI_dt(I,G,0.0,pp);
                    dG_start=zone3.dG_dt(I,G,0.0,pp);
                    break;
            }
            //I2=I+K1*H/2
            //G2=G+L1*H/2
            double I2 = I + dI_start * dt/2;
            double G2 = G + dG_start * dt/2;
            zone = getZoneType(G2, pp);
            double dI2 = 0.0;
            double dG2= 0.0;
            switch (zone){
                case HUNGER:
                    dI2 =zone1.dI_dt(I2,G2,0.0,pp);
                    dG2=zone1.dG_dt(I2,G2,0.0,pp);
                    break;
                case NOT_HUNGER:
                    dI2 = zone2.dI_dt(I2,G2,0.0,pp);
                    dG2=zone2.dG_dt(I2,G2,0.0,pp);
                    break;
                case CRITICAL:
                    dI2 = zone3.dI_dt(I2,G2,0.0,pp);
                    dG2=zone3.dG_dt(I2,G2,0.0,pp);
                    break;
            }
            //I3=I+K2*H/2
            //G3=G+L2*H/2
            double I3 = I + dI2 * dt/2;
            double G3 = G + dG2 * dt/2;
            zone = getZoneType(G3, pp);
            double dI3 = 0.0;
            double dG3= 0.0;
            switch (zone){
                case HUNGER:
                    dI3 =zone1.dI_dt(I3,G3,0.0,pp);
                    dG3=zone1.dG_dt(I3,G3,0.0,pp);
                    break;
                case NOT_HUNGER:
                    dI3 = zone2.dI_dt(I3,G3,0.0,pp);
                    dG3=zone2.dG_dt(I3,G3,0.0,pp);
                    break;
                case CRITICAL:
                    dI3 = zone3.dI_dt(I3,G3,0.0,pp);
                    dG3=zone3.dG_dt(I3,G3,0.0,pp);
                    break;
            }

            //I_end=I+K3*H
            //G_end=G+L3*H
            double I_end = I + dI3 * dt;
            double G_end = G + dG3 * dt;
            zone = getZoneType(G_end, pp);
            double dI_end = 0.0;
            double dG_end= 0.0;
            switch (zone){
                case HUNGER:
                    dI_end =zone1.dI_dt(I_end,G_end,0.0,pp);
                    dG_end=zone1.dG_dt(I_end,G_end,0.0,pp);
                    break;
                case NOT_HUNGER:
                    dI_end = zone2.dI_dt(I_end,G_end,0.0,pp);
                    dG_end=zone2.dG_dt(I_end,G_end,0.0,pp);
                    break;
                case CRITICAL:
                    dI_end = zone3.dI_dt(I_end,G_end,0.0,pp);
                    dG_end=zone3.dG_dt(I_end,G_end,0.0,pp);
                    break;
            }
           //y_i+1=yi+H/6(K1+2K2+2K3+K4)
            I = I + (dt/6)*(dI_start+2*dI2+2*dI3+dI_end);
            G = G+ (dt/6)*(dG_start+2*dG2 +2* dG3 +dG_end);

            System.out.printf("Время: %.3f ч | Зона: %-10s | G = %.5f | I = %.5f%n",
                    i * dt, zone, G, I);
        }



    }






    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(" Модель I-G: Симуляция (S = 0)");

        //Ввод параметров пациента
        System.out.println("\nИндивидуальные параметры");
        System.out.print("Alpha (1/ч): ");     double alpha = scanner.nextDouble();
        System.out.print("Betta (1/Ед*ч): "); double betta = scanner.nextDouble();
        System.out.print("Gamma (1/ч): ");     double gamma = scanner.nextDouble();
        System.out.print("Sigma (1/Ед*ч): "); double sigma = scanner.nextDouble();
        System.out.print("Mu (1/ч): ");        double mu = scanner.nextDouble();

        PatientParameters pp = new PatientParameters(alpha, betta, gamma, sigma, mu);

        System.out.println("\nНачальное состояние");
        System.out.print("Начальная глюкоза G: "); double G = scanner.nextDouble();
        System.out.print("Начальный инсулин I: ");   double I = scanner.nextDouble();
        /*List<Double> timeEuler = new ArrayList<>();
        List<Double> glucoseEuler = new ArrayList<>();
        List<Double> insulinEuler = new ArrayList<>();*/

        //Euler(I,G,pp,timeEuler,glucoseEuler,insulinEuler);

        System.out.println("\n Метод Рунге Кутты 4-го порядка");

        List<Double> timeRK = new ArrayList<>();
        List<Double> glucoseRK = new ArrayList<>();
        List<Double> insulinRK = new ArrayList<>();

        RungeKutta(I,G,pp,timeRK,glucoseRK,insulinRK);


        //Аналитический поиск точки равновесия
        System.out.println("\nТочка равновесия (S = 0)");
        SingularPoints eq = SingularPoints.find(pp);
        System.out.println(eq);


         System.out.println("\nАнализ устойчивости");
         EigenValues eigen = new EigenValues();
         eigen.analyzeZoneFirst(pp);
         eigen.analyzeZoneSecond(pp);
         eigen.analizeZoneThird(pp);

        scanner.close();


        Graphs window = new Graphs(glucoseRK,insulinRK);
       window.setVisible(true);
    }
}