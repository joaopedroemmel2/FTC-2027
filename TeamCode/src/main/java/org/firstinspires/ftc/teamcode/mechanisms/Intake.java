package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    private DcMotorEx intakeMotor;

    public void init(HardwareMap hwmap) {
        intakeMotor = hwmap.get(DcMotorEx.class, "Intake");
        intakeMotor.setDirection(DcMotorSimple.Direction.FORWARD);
    }

    public void setMotorPower(double power) {
        intakeMotor.setPower(power);
    }

    public void stopMotor() {
        intakeMotor.setPower(0);
    }
}
