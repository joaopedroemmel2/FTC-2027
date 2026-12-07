package org.firstinspires.ftc.teamcode.mechanisms;

/**
 * Tabela distância -> RPM com interpolação linear.
 * Valores iniciais estimados; substitua pelos medidos no OpMode "ShooterCalibration".
 */
public class ShooterTable {

    /** Distância horizontal câmera->tag (m), em ordem crescente. */
    public static double[] DISTANCE_M = {0.75, 1.00, 1.50, 2.00, 2.50, 3.00, 3.50};
    /** RPM do flywheel para cada distância acima. */
    public static double[] RPM = {1650, 1850, 2200, 2500, 2800, 3050, 3300};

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
