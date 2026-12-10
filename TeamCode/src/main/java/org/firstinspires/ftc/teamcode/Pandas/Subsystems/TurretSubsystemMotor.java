package org.firstinspires.ftc.teamcode.Pandas.Subsystems;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.Pandas.RobotConstants;

public class TurretSubsystemMotor extends SubsystemBase {
    MotorEx turret;
    PIDFController turretPID;
    Limelight3A limeLight;
    LLResult result;

    public TurretSubsystemMotor(HardwareMap hwMap) {
        turret = new MotorEx(hwMap, RobotConstants.Hardware.TURRET);
        turret.setInverted(RobotConstants.Shooter.TURRET_REVERSED);

        turretPID = new PIDFController(new PIDFCoefficients(RobotConstants.Shooter.TURRET_kP, RobotConstants.Shooter.TURRET_kI, RobotConstants.Shooter.TURRET_kD, RobotConstants.Shooter.TURRET_kV));
        turretPID.setTolerance(RobotConstants.Shooter.TURRET_TOLERANCE);

        limeLight = hwMap.get(Limelight3A.class, RobotConstants.Hardware.LIMELIGHT);
        limeLight.setPollRateHz(100);
        limeLight.start();
        limeLight.pipelineSwitch(0);
        result = limeLight.getLatestResult();
    }

    @Override
    public void periodic() {
        super.periodic();
        result = limeLight.getLatestResult();
    }

    /**
     * check if a position is within set within safe min and max range
     * @param position position that is checked
     * @return if position is within safe range
     */
    public boolean checkInTurretRange(double position) {
        return position >= RobotConstants.Shooter.MIN_TURRET_POSITION && position <= RobotConstants.Shooter.MAX_TURRET_POSITION;
    }

    public double getTx() {
        return result.getTx();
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

    public double calculatePID() {
        return RobotConstants.clamp(turretPID.calculate(result.getTx(), 0 ), 0, 1);
    }

    /**
     * does not automatically check if it exceeds min and max range
     */
    public void holdAimMotorEx() {
        if (result != null && result.isValid()) {
            //turret.set(calculatePID());
            turret.set(RobotConstants.clamp(result.getTx(), 0, 1));
        }
        else {
            turret.stopMotor();
        }
    }

}
