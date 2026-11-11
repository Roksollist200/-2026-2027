package org.example;

import java.util.List;

public class MethodRungeKutta {
    public static void RungeKutta(double I, double G, double S, PatientParameters pp, List<Double> time, List<Double> glucose, List<Double> insulin) {
        double dt = 0.005;
        double steps = 5000;
        ZoneSelection zonesContainer = new ZoneSelection();
        time.add(0.0);
        glucose.add(G);
        insulin.add(I);
        for (int i = 0; i < steps; i++) {
            // Первый этап
            CalculationStepResult result1 = CalculationStepResult.calculateStep(I, G, S, pp, zonesContainer);

            double dI_start = result1.getI();
            double dG_start = result1.getG();
//           //I2=I+K1*H/2
//           //G2=G+L1*H/2
            double I2 = I + dI_start * dt / 2;
            double G2 = G + dG_start * dt / 2;
            CalculationStepResult result2 = CalculationStepResult.calculateStep(I2, G2, S, pp, zonesContainer);
            double dI2 = result2.getI();
            double dG2 = result2.getG();
            // Третий этап
            // I3=I+K2*H/2
//          //G3=G+L2*H/2
            double I3 = I + dI2 * dt / 2;
            double G3 = G + dG2 * dt / 2;
            CalculationStepResult result3 = CalculationStepResult.calculateStep(I3, G3, S, pp, zonesContainer);
            double dI3 = result3.getI();
            double dG3 = result3.getG();
//
//          //I_end=I+K3*H
//          //G_end=G+L3*H
            double I_end = I + dI3 * dt;
            double G_end = G + dG3 * dt;

            CalculationStepResult result4 = CalculationStepResult.calculateStep(I_end, G_end, S, pp, zonesContainer);

            double dI_end = result4.getI();
            double dG_end = result4.getG();

            // Вычисляем новые значения
            //y_i+1=yi+H/6(K1+2K2+2K3+K4)
            I = I + (dt / 6) * (dI_start + 2 * dI2 + 2 * dI3 + dI_end);
            G = G + (dt / 6) * (dG_start + 2 * dG2 + 2 * dG3 + dG_end);
            // Сохраняем результаты
            time.add((i + 1) * dt);
            glucose.add(G);
            insulin.add(I);

            // Определяем зону для нового значения G
            ZoneSelection.ZoneType zone =
                    ZoneSelection.getCurrentZone(G, pp);

            System.out.printf(
                    "Время: %.3f ч | Зона: %-10s | G = %.5f | I = %.5f%n",
                    (i + 1) * dt, zone, G, I);
        }
    }
}
