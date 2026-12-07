package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.follower.Follower;
import com.pedropathing.localization.Localizer;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {

    // Trocar pela saída do PinpointTuner (quarta)
    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("Odo");
        c.xPodOffset.set(-84.0);
        c.yPodOffset.set(-168.0);
        c.offsetUnits.set(DistanceUnit.MM);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
    });

    // Mesmas direções do MecanumDrive. Conferir com o MecanumTuner (quarta)
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("LFMotor");
        c.frontRightName.set("RFMotor");
        c.backLeftName.set("LBMotor");
        c.backRightName.set("RBMotor");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    // Colar aqui a saída do ForesightTuner (quarta)
    public static ForesightConfig foresightConfig;

    public static Follower create(HardwareMap hwmap, Localizer localizer) {
        return new Follower(localizer, new Mecanum(hwmap, drivetrainConfig), new Foresight(foresightConfig));
    }
}
