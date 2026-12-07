package org.firstinspires.ftc.teamcode.mechanisms;

/**
 * Tabela distância -> RPM com interpolação linear.
 * Valores iniciais estimados pela balística (saída a 55°, alvo = centro da abertura da CELL a ~1,51 m);
 * substitua pelos medidos no OpMode "ShooterCalibration".
 */
public class ShooterTable {

    /** Distância horizontal robô->tag da CELL de cima (m), em ordem crescente. */
    public static double[] DISTANCE_M = {1.0, 1.2, 1.4, 1.6, 1.8};
    /** RPM do flywheel para cada distância acima. */
    public static double[] RPM = {4200, 3300, 3100, 3050, 3050};

    /** RPM usado quando não há tag visível. */
    public static double DEFAULT_RPM = 3100;

    public static double rpmForDistance(double distanceM) {
        if (Double.isNaN(distanceM)) return DEFAULT_RPM;

        int n = DISTANCE_M.length;
        if (distanceM <= DISTANCE_M[0]) return RPM[0];
        if (distanceM >= DISTANCE_M[n - 1]) return RPM[n - 1];

        int i = 1;
        while (DISTANCE_M[i] < distanceM) i++;
        double t = (distanceM - DISTANCE_M[i - 1]) / (DISTANCE_M[i] - DISTANCE_M[i - 1]);
        return RPM[i - 1] + t * (RPM[i] - RPM[i - 1]);
    }
}
