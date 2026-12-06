package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Flywheel {
    public DcMotorEx m1;
    public DcMotorEx m2;

    private double encoderCPM = 28;

    private double gearRatio = 1;
    private double kV, kS, kP;

    public void init(HardwareMap hwmap) {
        m1 = hwmap.get(DcMotorEx.class, "LeftFlywheel");
        m2 = hwmap.get(DcMotorEx.class, "RightFlywheel");
        m1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        m2.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        m1.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void setMotorPower(double power) {
        m1.setPower(power);
        m2.setPower(power);
    }

    public void stopMotors() {
        m1.setPower(0);
        m2.setPower(0);
    }

    public void setMotorRPM(double targetRPM) {
        double error = targetRPM - getRPM();
        double ff = (kV * targetRPM) + kS;
        double fb = error * kP;
        double power = ff + fb;

        setMotorPower(power);
    }

    public double getTicksPerSec() {
        return m1.getVelocity();
    }

    public double getRPM() {
        return ((getTicksPerSec()/ encoderCPM) * 60) / gearRatio;
    }
}
