package org.firstinspires.ftc.teamcode.teleOps;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.mechanisms.Flywheel;
import org.firstinspires.ftc.teamcode.mechanisms.Limelight;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;

@TeleOp
public class TeleOpMain extends OpMode {
    double forward, strafe, rotate;
    Limelight limelight;
    MecanumDrive drive;
    Flywheel flywheel;
    boolean fieldRelative = false;

    @Override
    public void init() {
        limelight = new Limelight();
        limelight.init(hardwareMap);

        drive = new MecanumDrive();
        drive.init(hardwareMap);

        flywheel = new Flywheel();
        flywheel.init(hardwareMap);
    }

    @Override
    public void loop() {
        forward = -gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;
        drive.Drive(forward, strafe, rotate);

        if (gamepad1.dpadDownWasPressed()) {
            fieldRelative = !fieldRelative;
        }

        if (fieldRelative) {
            drive.DriveFieldRelative(forward, strafe, rotate);
        } else {
            drive.Drive(forward, strafe, rotate);
        }

        telemetry.addData("Modo de direção",
                fieldRelative ? "Field-Centric" : "Robot-Centric");
        telemetry.update();
    }
}
