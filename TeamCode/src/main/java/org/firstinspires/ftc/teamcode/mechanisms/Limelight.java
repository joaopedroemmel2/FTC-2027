package org.firstinspires.ftc.teamcode.mechanisms;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.LLStatus;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
public class Limelight {
    Limelight3A limelight;


    public void init(HardwareMap hwmap) {

        limelight = hwmap.get(Limelight3A.class, "Limelight");
        limelight.setPollRateHz(100);
        limelight.pipelineSwitch(0);
        limelight.start();
    }

    public double getDistance() {
        LLResult result = limelight.getLatestResult();
        if (result == null || !result.isValid() || result.getStaleness() > 100) {
            return Double.NaN;
        }

        Position highest = null;
        for (LLResultTypes.FiducialResult t : result.getFiducialResults()) {
            Position p = t.getTargetPoseRobotSpace().getPosition().toUnit(DistanceUnit.METER);
            if (highest == null || p.z > highest.z) highest = p;
        }
        if (highest == null) return Double.NaN;

        double d = Math.hypot(highest.x, highest.y);
        return d > 0 ? d : Double.NaN; // 0 = Limelight não enviou o dado 3D
    }
}
