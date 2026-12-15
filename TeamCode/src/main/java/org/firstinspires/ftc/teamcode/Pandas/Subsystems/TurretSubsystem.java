package org.firstinspires.ftc.teamcode.Pandas.Subsystems;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;
import org.firstinspires.ftc.teamcode.Pandas.RobotConstants;
import java.util.LinkedList;

public class TurretSubsystem extends SubsystemBase {
    ServoEx turret;
    Limelight3A limeLight;
    LLResult result;
    LinkedList<Double> lastResults;



    public TurretSubsystem(HardwareMap hwMap) {
//        turret = new CRServoEx(hwMap, RobotConstants.Hardware.TURRET);
//        turret = new ServoEx(hwMap, RobotConstants.Hardware.TURRET, RobotConstants.Shooter.MIN_TURRET_POSITION, RobotConstants.Shooter.MAX_TURRET_POSITION);
//        turret = new ServoEx(hwMap, RobotConstants.Hardware.TURRET);

        lastResults = new LinkedList<Double>();
        turret = new ServoEx(hwMap, RobotConstants.Hardware.TURRET, RobotConstants.Shooter.TURRET_SERVO_RANGE);
        limeLight = hwMap.get(Limelight3A.class, RobotConstants.Hardware.LIMELIGHT);

        turret.setInverted(RobotConstants.Shooter.TURRET_REVERSED);

        limeLight.setPollRateHz(100);
        limeLight.start();
        limeLight.pipelineSwitch(0);
        result = limeLight.getLatestResult();
    }

    @Override
    public void periodic() {
        super.periodic();
        result = limeLight.getLatestResult();
        lastResults.addLast(getTx());
        while (lastResults.size() >= RobotConstants.Shooter.LAST_RESULTS_AVERAGED) {
            lastResults.removeFirst();
        }
    }

    public void setAngle(double angle) {
        //takes range and centers zero (TURRET_FORWARD_OFFSET)

        turret.set(RobotConstants.clamp(angle, -0.3, 0.3) + RobotConstants.Shooter.TURRET_FORWARD_OFFSET);
    }

    public void setPipeline(int pipeline) {
        limeLight.pipelineSwitch(pipeline);
    }

    public int getPipeline() {
        return result.getPipelineIndex();
    }

    public double getPos() {
        return turret.get()-RobotConstants.Shooter.TURRET_FORWARD_OFFSET;
    }

    public double getTarget() {
        return getAverageOfLinkedList(lastResults);
    }

    public boolean checkInTurretRange(double position) {
        return position >= RobotConstants.Shooter.MIN_TURRET_POSITION && position <= RobotConstants.Shooter.MAX_TURRET_POSITION;
    }

    public double getTx() {
        if (result != null) {
            return result.getTx();
        }
        return 0;
    }

    public double getTy() {
        return result.getTy();
    }

    public boolean isValidResult() {
        return result.isValid();
    }

    public boolean isConnected() {
        return limeLight.isConnected();
    }

    public boolean isRunning() {
        return limeLight.isRunning();
    }

    public Long getTimeSinceLastUpdate() {
        return limeLight.getTimeSinceLastUpdate();
    }

    private double getAverageOfLinkedList(LinkedList<Double> lst) {
        double total = 0;
        for (int i = 0; i < lst.size(); i++) {
            total += lst.get(i);
        }
        return total/lst.size();
    }
}