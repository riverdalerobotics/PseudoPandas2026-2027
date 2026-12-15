package org.firstinspires.ftc.teamcode.Pandas.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.controller.PIDFController;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import org.firstinspires.ftc.teamcode.Pandas.RobotConstants;

public class ShooterSubsystem extends SubsystemBase {
    MotorEx flywheel;
    PIDFController pidController;
    double lastSetSpeed;
//    ServoEx hoodSwaper;

    public ShooterSubsystem (HardwareMap hwMap) {
        lastSetSpeed = 0;
        flywheel = new MotorEx(hwMap, RobotConstants.Hardware.FLYWHEEL);
        //hoodSwaper = new ServoEx(hwMap, RobotConstants.Hardware.HOOD_SWAPER, RobotConstants.Shooter.MIN_HOOD_ANGLE, RobotConstants.Shooter.MAX_HOOD_ANGLE);
        //flywheel
        flywheel.setZeroPowerBehavior(RobotConstants.Shooter.DEFAULT_BEHAVIOR);
        flywheel.setInverted(RobotConstants.Shooter.FLYWHEEL_REVERSED);
        pidController = new PIDFController(RobotConstants.Control.kP, RobotConstants.Control.kI, RobotConstants.Control.kD, RobotConstants.Control.kV);
        pidController.setTolerance(RobotConstants.Shooter.FLYWHEEL_VELOCITY_TOLERANCE);
    }

    public ShooterSubsystem(HardwareMap hwMap, PIDFController pidController) {
        lastSetSpeed = 0;
        flywheel = new MotorEx(hwMap, RobotConstants.Hardware.FLYWHEEL);
        //hoodSwaper = new ServoEx(hwMap, RobotConstants.Hardware.HOOD_SWAPER, RobotConstants.Shooter.MIN_HOOD_ANGLE, RobotConstants.Shooter.MAX_HOOD_ANGLE);
        //flywheel
        flywheel.setZeroPowerBehavior(RobotConstants.Shooter.DEFAULT_BEHAVIOR);
        flywheel.setInverted(RobotConstants.Shooter.FLYWHEEL_REVERSED);

        pidController.setTolerance(RobotConstants.Shooter.FLYWHEEL_VELOCITY_TOLERANCE);
        this.pidController = pidController;
    }

//    public void setHoodPos(double angle) {
//        hoodSwaper.set(angle);
//    }
    /*
    public double getServoAngle() {
        return hoodSwaper.get();
    }

     */

    public PIDFController getPidController() {
        return pidController;
    }

    public double getVelocity() {
        return -flywheel.getCorrectedVelocity();
    }

    public void setSpeed(double speed) {
        flywheel.set(speed);
        lastSetSpeed = speed;
    }

    public void stopFlywheel() {
        flywheel.stopMotor();
    }

    public double getLastSetSpeed() {
        return lastSetSpeed;
    }
}
