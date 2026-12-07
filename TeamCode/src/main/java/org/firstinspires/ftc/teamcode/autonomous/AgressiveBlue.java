package org.firstinspires.ftc.teamcode.autonomous;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import org.firstinspires.ftc.teamcode.mechanisms.Flywheel;
import org.firstinspires.ftc.teamcode.mechanisms.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.Limelight;
import org.firstinspires.ftc.teamcode.mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.mechanisms.RampS;
import org.firstinspires.ftc.teamcode.mechanisms.ShooterTable;

/**
 * 1. Lança os 4 pólens pré-carregados na colmeia 1 (1 TIP).
 * 2. Pega 4 pólens na FLOWER do meio do caminho e lança na colmeia 2.
 * 3. Pega os pólens da FLOWER em frente à colmeia 2, vai para o estacionamento e lança de lá.
 *
 * O robô não faz strafe: todo caminho é uma curva que o robô percorre andando de frente ou de ré.
 */
@Autonomous
public class AgressiveBlue extends OpMode {

    // Polegadas (campo 0-144), heading em graus. TODAS as poses são exemplos: meça no campo.
    // O heading de cada pose é para onde o robô aponta ao chegar (shooter e Ramp ficam na frente).
    static final PoseFactory poses = PoseFactory.degrees();
    static final Pose START    = poses.of(56, 8, 90);    // posição inicial, já mirando a colmeia 1
    static final Pose FLOWER_1 = poses.of(40, 60, 180);  // FLOWER no meio do caminho
    static final Pose SHOOT_2  = poses.of(60, 100, 135); // 55-67 pol da colmeia 2, mirando nela
    static final Pose FLOWER_2 = poses.of(36, 110, 135); // FLOWER em frente à colmeia 2
    static final Pose PARK     = poses.of(50, 90, 135);  // estacionamento, mirando a colmeia 2

    enum State { SPIN_UP, SHOOT_1, TO_FLOWER_1, COLLECT_1, TO_HIVE_2, SHOOT_2, TO_FLOWER_2, COLLECT_2, TO_PARK, SHOOT_3, DONE }

    Follower follower;
    MecanumDrive drive = new MecanumDrive();
    Limelight limelight = new Limelight();
    Flywheel flywheel = new Flywheel();
    Intake intake = new Intake();
    RampS ramps = new RampS();

    Path toFlower1, toHive2, toFlower2, toPark;
    ElapsedTime timer = new ElapsedTime();
    State state = State.SPIN_UP;

    @Override
    public void init() {
        drive.init(hardwareMap); // configura os motores e o Pinpoint
        follower = Constants.create(hardwareMap, drive.localizer);
        follower.setPose(START);

        limelight.init(hardwareMap);
        flywheel.init(hardwareMap);
        intake.init(hardwareMap);
        ramps.init(hardwareMap);

        toFlower1 = forward(START, FLOWER_1);
        toHive2   = forward(FLOWER_1, SHOOT_2);
        toFlower2 = forward(SHOOT_2, FLOWER_2);
        toPark    = backward(FLOWER_2, PARK); // de ré, continua mirando a colmeia 2
    }

    @Override
    public void start() {
        timer.reset();
    }

    @Override
    public void loop() {
        follower.update(); // sempre, todo loop: atualiza a odometria e manda potência nas rodas

        flywheel.setMotorRPM(ShooterTable.rpmForDistance(limelight.getDistance()));

        switch (state) {
            case SPIN_UP: // o flywheel parte do zero no primeiro tiro
                if (timer.seconds() > 1.0) startShooting(State.SHOOT_1);
                break;
            case SHOOT_1:
                if (timer.seconds() > 2.0) goCollect(toFlower1, State.TO_FLOWER_1);
                break;
            case TO_FLOWER_1:
                if (!follower.isBusy()) startCollecting(State.COLLECT_1);
                break;
            case COLLECT_1:
                if (timer.seconds() > 1.5) leave(toHive2, State.TO_HIVE_2);
                break;
            case TO_HIVE_2:
                if (!follower.isBusy()) startShooting(State.SHOOT_2);
                break;
            case SHOOT_2:
                if (timer.seconds() > 2.0) goCollect(toFlower2, State.TO_FLOWER_2);
                break;
            case TO_FLOWER_2:
                if (!follower.isBusy()) startCollecting(State.COLLECT_2);
                break;
            case COLLECT_2:
                if (timer.seconds() > 1.5) leave(toPark, State.TO_PARK);
                break;
            case TO_PARK:
                if (!follower.isBusy()) startShooting(State.SHOOT_3);
                break;
            case SHOOT_3:
                if (timer.seconds() > 2.0) {
                    stopShooting();
                    state = State.DONE;
                }
                break;
            case DONE:
                break;
        }

        telemetry.addData("Estado", state);
        telemetry.addData("Pose", follower.pose());
        telemetry.update();
    }

    /**
     * Curva que sai de a apontando para a.heading e chega em b apontando para b.heading.
     * Com tangent() o robô sempre olha para onde anda, então não precisa de strafe.
     */
    static Path forward(Pose a, Pose b) {
        double d = a.distance(b) / 3;
        return curve(a,
                new Pose(a.x() + d * Math.cos(a.heading()), a.y() + d * Math.sin(a.heading())),
                new Pose(b.x() - d * Math.cos(b.heading()), b.y() - d * Math.sin(b.heading())),
                b).tangent();
    }

    /** Igual ao forward(), mas andando de ré: a frente do robô continua apontando para a.heading / b.heading. */
    static Path backward(Pose a, Pose b) {
        double d = a.distance(b) / 3;
        return curve(a,
                new Pose(a.x() - d * Math.cos(a.heading()), a.y() - d * Math.sin(a.heading())),
                new Pose(b.x() + d * Math.cos(b.heading()), b.y() + d * Math.sin(b.heading())),
                b).reverseTangent();
    }

    void startShooting(State next) {
        ramps.setPower(0.6);        // levanta o bloqueador
        intake.setMotorPower(0.6);  // empurra o pólen até o flywheel
        timer.reset();
        state = next;
    }

    void stopShooting() {
        ramps.setPower(0.3);        // abaixa o bloqueador
        intake.stopMotor();
    }

    void goCollect(Path path, State next) {
        stopShooting();
        intake.setMotorPower(0.6);
        follower.follow(path);
        state = next;
    }

    void startCollecting(State next) {
        // aqui entra a sequência do Ramp para pegar o pólen na FLOWER
        timer.reset();
        state = next;
    }

    void leave(Path path, State next) {
        intake.stopMotor();
        follower.follow(path);
        state = next;
    }
}
