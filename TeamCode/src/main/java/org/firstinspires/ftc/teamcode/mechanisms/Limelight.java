package org.firstinspires.ftc.teamcode.mechanisms;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.LLStatus;
import com.qualcomm.hardware.limelightvision.Limelight3A;
public class Limelight {
    Limelight3A limelight;


    public void init() {

        limelight = hardwareMap.get(Limelight3A.class, "Limelight");
        limelight.setPollRateHz(100);
        limelight.start();


    }

    public void getResults(int pipeline) {
        limelight.pipelineSwitch(pipeline);
        //Identificação de Apriltag é a Pipeline 0
        //Identificação de elemento de jogo (Azul) é a Pipeline 1
        //Identificação de elemento de jogo (Vermelho) é a Pipeline 2
        LLResult result = limelight.getLatestResult();
        if (result != null && result.isValid()) {
            double tx = result.getTx(); // Distância horizontal
            double ty = result.getTy(); // Distância vertical
            double ta = result.getTa(); // O quanto está ocupando a tela
        }




    }
}
