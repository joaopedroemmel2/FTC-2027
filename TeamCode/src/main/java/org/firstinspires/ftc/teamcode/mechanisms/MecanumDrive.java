package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.hardware.rev.Rev9AxisImuOrientationOnRobot;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class MecanumDrive {
    private DcMotor LFMotor, LBMotor, RFMotor, RBMotor;
    private IMU imu;

    public void init(HardwareMap hwmap) {
        LFMotor = hwmap.get(DcMotor.class, "LFMotor");
        LBMotor = hwmap.get(DcMotor.class, "LBMotor");
        RFMotor = hwmap.get(DcMotor.class, "RFMotor");
        RBMotor = hwmap.get(DcMotor.class, "RBMotor");

        LFMotor.setDirection(DcMotor.Direction.REVERSE);
        LBMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        LFMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        LBMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        RFMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        RBMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        imu = hwmap.get(IMU.class, "imu");
        RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
                RevHubOrientationOnRobot.UsbFacingDirection.DOWN);
        imu.initialize(new IMU.Parameters(RevOrientation));
    }

    public void Drive(double forward, double strafe, double rotate) {
        double frontLeftPower = forward + strafe + rotate;
        double backLeftPower = forward - strafe + rotate;
        double frontRightPower = forward - strafe - rotate;
        double backRightPower = forward + strafe - rotate;

        double maxPower = 1.0;

        maxPower = Math.max(maxPower, Math.abs(frontLeftPower));
        maxPower = Math.max(maxPower, Math.abs(backLeftPower));
        maxPower = Math.max(maxPower, Math.abs(frontRightPower));
        maxPower = Math.max(maxPower, Math.abs(backRightPower));

        LFMotor.setPower(frontLeftPower / maxPower);
        LBMotor.setPower(backLeftPower / maxPower);
        RFMotor.setPower(frontRightPower / maxPower);
        RBMotor.setPower(backRightPower / maxPower);
    }

    public void DriveFieldRelative(double forward, double strafe, double rotate) {
        double theta = Math.atan2( forward, strafe);
        double r = Math.hypot(strafe, forward);
        theta = AngleUnit.normalizeRadians(theta -
                imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS));

        double newforward = r * Math.sin(theta);
        double newstrafe = r * Math.cos(theta);

        this.Drive(newforward, newstrafe, rotate);
    }
}
