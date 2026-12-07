package org.firstinspires.ftc.teamcode.teleOps.tuning;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.Flywheel;
import org.firstinspires.ftc.teamcode.mechanisms.Limelight;

import java.util.ArrayList;
import java.util.List;

/**
 * Monta a tabela distância -> RPM do ShooterTable.
 *
 * 1. Pare o robô de frente para o alvo a uma distância (ex.: 1,0 m).
 * 2. dpad cima/baixo: RPM +/- passo. dpad esquerda/direita: muda o passo.
 * 3. Arremesse alguns pólens. Quando acertar 4-5 de 5, aperte A para gravar (distância, RPM).
 *    B apaga o último ponto.
 * 4. Repita a cada ~0,25-0,5 m e copie os pontos da telemetria para o ShooterTable.
 */
@TeleOp
public class ShooterCalibration extends OpMode {
    Limelight limelight = new Limelight();
    Flywheel flywheel = new Flywheel();

    double targetRPM = 2500;
    double[] steps = {10, 50, 100, 250};
    int stepIdx = 2;
    List<String> points = new ArrayList<>();

    @Override
    public void init() {
        limelight.init(hardwareMap);
        flywheel.init(hardwareMap);
    }

    @Override
    public void loop() {
        double distance = limelight.getDistance(); // NaN se não vê a tag

        if (gamepad1.dpadRightWasPressed() && stepIdx < steps.length - 1) stepIdx++;
        if (gamepad1.dpadLeftWasPressed() && stepIdx > 0) stepIdx--;
        if (gamepad1.dpadUpWasPressed()) targetRPM += steps[stepIdx];
        if (gamepad1.dpadDownWasPressed()) targetRPM = Math.max(0, targetRPM - steps[stepIdx]);

        flywheel.setMotorRPM(targetRPM);

        if (gamepad1.aWasPressed() && !Double.isNaN(distance)) {
            points.add(String.format("%.2f m -> %.0f RPM", distance, targetRPM));
        }
        if (gamepad1.bWasPressed() && !points.isEmpty()) {
            points.remove(points.size() - 1);
        }

        telemetry.addData("Tag visível", !Double.isNaN(distance));
        telemetry.addData("Distância (m)", "%.3f", distance);
        telemetry.addData("Passo", steps[stepIdx]);
        telemetry.addData("RPM alvo / atual", "%.0f / %.0f", targetRPM, flywheel.getRPM());
        telemetry.addLine("--- Pontos gravados (A grava, B apaga último) ---");
        for (String p : points) telemetry.addLine(p);
        telemetry.update();
    }

    @Override
    public void stop() {
        flywheel.stopMotors();
    }
}
