package org.firstinspires.ftc.teamcode.Pandas.Subsystems;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.Pandas.Constants;

public class TurretSubsystemMotor extends SubsystemBase {
    MotorEx turret;
    PIDFController turretPID;
    Limelight3A limeLight;
    LLResult result;

    public TurretSubsystemMotor(HardwareMap hwMap) {
        turret = new MotorEx(hwMap, Constants.Hardware.TURRET);
        turret.setInverted(Constants.Shooter.TURRET_REVERSED);

        turretPID = new PIDFController(new PIDFCoefficients(Constants.Shooter.TURRET_kP, Constants.Shooter.TURRET_kI, Constants.Shooter.TURRET_kD, Constants.Shooter.TURRET_kV));
        turretPID.setTolerance(Constants.Shooter.TURRET_TOLERANCE);

        limeLight = hwMap.get(Limelight3A.class, Constants.Hardware.LIMELIGHT);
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
        return position >= Constants.Shooter.MIN_TURRET_POSITION && position <= Constants.Shooter.MAX_TURRET_POSITION;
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
        return Constants.clamp(turretPID.calculate(result.getTx(), 0 ), 0, 1);
    }

    /**
     * does not automatically check if it exceeds min and max range
     */
    public void holdAimMotorEx() {
        if (result != null && result.isValid()) {
            //turret.set(calculatePID());
            turret.set(Constants.clamp(result.getTx(), 0, 1));
        }
        else {
            turret.stopMotor();
        }
    }

}
