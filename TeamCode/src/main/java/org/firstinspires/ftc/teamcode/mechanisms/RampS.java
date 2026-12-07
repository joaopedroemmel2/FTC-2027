package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class RampS {
    Servo servo1;

    public void init(HardwareMap hwmap){
        servo1 = hwmap.get(Servo.class, "servo1");
        servo1.setPosition(0.3);
    }

    public void setPower(double power){
        servo1.setPosition(power);
    }
}
