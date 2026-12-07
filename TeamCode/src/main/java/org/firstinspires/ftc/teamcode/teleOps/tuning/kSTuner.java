package org.firstinspires.ftc.teamcode.teleOps.tuning;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.mechanisms.Flywheel;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;

@TeleOp
public class kSTuner extends OpMode {
    Flywheel flywheel = new Flywheel();
    Intake intake = new Intake();

    public static double kS = 0;

    double[] increments = {0.000001, 0.00001, 0.0001, 0.001, 0.01};
    int incrementIdx = 4;

    @Override
    public void init() {
        flywheel.init(hardwareMap);
        intake.init(hardwareMap);
    }

    @Override
    public void loop() {
        if(gamepad1.x) {
            intake.setMotorPower(0.6);
        } else if (gamepad1.y) {intake.setMotorPower(-0.6);} else {intake.stopMotor();}

        if (gamepad1.dpadRightWasPressed() && incrementIdx < 4) {
            incrementIdx++;
        } else if (gamepad1.dpadLeftWasPressed() && incrementIdx > 0) {
            incrementIdx--;
        }

        double currentStep = increments[incrementIdx];

        if(gamepad1.dpadUpWasPressed()) {kS += currentStep;}
        if (gamepad1.dpadDownWasPressed()) {kS -= currentStep;}

        flywheel.setMotorPower(kS);

        telemetry.addData("Step", "%.6f", currentStep);
        telemetry.addData("kS", kS);
        telemetry.addData("RPM", flywheel.getRPM());
        telemetry.addData("Ticks per Sec", flywheel.getTicksPerSec());
        telemetry.addData("M1 corrente:", flywheel.m1.getCurrent(CurrentUnit.AMPS));
        telemetry.addData("M2 corrente:", flywheel.m2.getCurrent(CurrentUnit.AMPS));
    }
}
