package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.localization.Localizer;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.tuning.autotune.Procedure;
import com.pedropathing.tuning.autotune.Tuner;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.pedro.procedures.ForesightTuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.MecanumTuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.PinpointTuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.Tests;

public class Tuning {
    // Tuners go here

    @Tuner
    public static Procedure mecanumTuner() {
        return new MecanumTuner();
    }

    @Tuner
    public static Procedure pinpointTuner() {
        return new PinpointTuner();
    }

    @Tuner
    public static Procedure foresightTuner() {
        return new ForesightTuner(Tuning::localizer, h -> new Mecanum(h, Constants.drivetrainConfig));
    }

    @Tuner
    public static Procedure tests() {
        return new Tests(h -> new Mecanum(h, Constants.drivetrainConfig), Tuning::localizer,
                () -> new Foresight(Constants.foresightConfig));
    }

    // Usa o MecanumDrive para o Pinpoint e os motores ficarem iguais aos do autônomo
    static Localizer localizer(HardwareMap h) {
        MecanumDrive drive = new MecanumDrive();
        drive.init(h);
        return drive.localizer;
    }
}
