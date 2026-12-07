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

        LLResultTypes.FiducialResult best = null;
        for (LLResultTypes.FiducialResult t : result.getFiducialResults()) {
            if (best == null || t.getTargetArea() > best.getTargetArea()) best = t;
        }
        if (best == null) return Double.NaN;

        Position p = best.getCameraPoseTargetSpace().getPosition().toUnit(DistanceUnit.METER);
        double d = Math.hypot(p.x, p.z);
        return d > 0 ? d : Double.NaN;

    }
}
