package org.firstinspires.ftc.teamcode.teleOps;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.Ramp;
import org.firstinspires.ftc.teamcode.mechanisms.RampS;
import org.firstinspires.ftc.teamcode.mechanisms.ShooterTable;
import org.firstinspires.ftc.teamcode.mechanisms.Flywheel;
import org.firstinspires.ftc.teamcode.mechanisms.Limelight;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;

@TeleOp
public class TeleOpMain extends OpMode {
    double forward, strafe, rotate;
    Limelight limelight;
    MecanumDrive drive;
    Flywheel flywheel;
    Intake intake;
    Ramp ramp;
    RampS ramps;
    boolean fieldRelative = false;
    boolean shooterOn = false;
    boolean telemetryOn = false;

    @Override
    public void init() {
        limelight = new Limelight();
        limelight.init(hardwareMap);

        drive = new MecanumDrive();
        drive.init(hardwareMap);

        flywheel = new Flywheel();
        flywheel.init(hardwareMap);

        intake = new Intake();
        intake.init(hardwareMap);

        ramp = new Ramp();
        ramp.init(hardwareMap);

        ramps = new RampS();
        ramps.init(hardwareMap);
    }

    @Override
    public void loop() {
        //Drivetrain
        forward = -gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        if (gamepad1.dpadDownWasPressed()) {
            fieldRelative = !fieldRelative;
        }

        if (fieldRelative) {
            drive.DriveFieldRelative(forward, strafe, rotate);
        } else {
            drive.Drive(forward, strafe, rotate);
        }
        //Shooter
        double distance = limelight.getDistance();
        double rpm = ShooterTable.rpmForDistance(distance);
        if (gamepad1.rightTriggerWasPressed()) {
            shooterOn = !shooterOn;
        }
        if (shooterOn) {
            flywheel.setMotorRPM(rpm);
        } else {
            flywheel.stopMotors();
        }
        //Intake
        if (gamepad1.a) {
            intake.setMotorPower(0.6);
        } else if (gamepad1.b) {
            intake.setMotorPower(-0.6);
        } else {
            intake.stopMotor();
        }
        //Ramp
        if (gamepad1.right_stick_button) {
            ramp.setMotorPower(0.6);
        } else if (gamepad1.left_stick_button) {
            ramp.setMotorPower(-0.6);
        } else {
            ramp.stopMotor();
        }
        //RampS
        if (gamepad1.dpadLeftWasPressed()) {
            ramps.setPower(0.3);
        } else if (gamepad1.dpadRightWasPressed()) {
            ramps.setPower(0.6);
        }
        //Telemetria
        if (gamepad1.xWasPressed()) {
            telemetryOn = !telemetryOn;
        }
        if (telemetryOn) {
            telemetry(distance, rpm);
        } else {
            telemetry.addLine("Telemetria desligada (X liga)");
        }


    }

    public void telemetry(double distance, double rpm) {
        telemetry.addData("Modo de direção", fieldRelative ? "Field-Centric" : "Robot-Centric");
        telemetry.addData("corrente LFMotor", drive.LFMotor.getCurrent(CurrentUnit.AMPS));
        telemetry.addData("corrente LBMotor", drive.LBMotor.getCurrent(CurrentUnit.AMPS));
        telemetry.addData("corrente RFMotor", drive.RFMotor.getCurrent(CurrentUnit.AMPS));
        telemetry.addData("corrente RBMotor", drive.RBMotor.getCurrent(CurrentUnit.AMPS));
        telemetry.addData("corrente intake", intake.intakeMotor.getCurrent(CurrentUnit.AMPS));
        telemetry.addData("corrente ramp", ramp.ramp.getCurrent(CurrentUnit.AMPS));
        telemetry.addData("Distância (m)", "%.2f", distance);
        telemetry.addData("RPM alvo / atual", "%.0f / %.0f", shooterOn ? rpm : 0, flywheel.getRPM());
        telemetry.update();
    }
}
