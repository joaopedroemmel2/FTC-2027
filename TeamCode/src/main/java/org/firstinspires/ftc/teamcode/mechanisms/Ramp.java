package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Ramp {
    public DcMotorEx ramp;

    public void init(HardwareMap hwmap) {
        ramp = hwmap.get(DcMotorEx.class, "Ramp");
    }

    public void setMotorPower(double power) {
        ramp.setPower(power);
    }

    public void stopMotor() {
        ramp.setPower(0);
    }
}
