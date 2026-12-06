package org.firstinspires.ftc.teamcode.Pandas.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import org.firstinspires.ftc.teamcode.Pandas.RobotConstants;

public class ShooterSubsystem extends SubsystemBase {
    MotorEx flywheel;
    ServoEx hoodSwaper;

    public ShooterSubsystem (HardwareMap hwMap) {
        flywheel = new MotorEx(hwMap, RobotConstants.Hardware.FLYWHEEL);
        //hoodSwaper = new ServoEx(hwMap, RobotConstants.Hardware.HOOD_SWAPER, RobotConstants.Shooter.MIN_HOOD_ANGLE, RobotConstants.Shooter.MAX_HOOD_ANGLE);
        //flywheel
        flywheel.setZeroPowerBehavior(RobotConstants.Shooter.DEFAULT_BEHAVIOR);
        flywheel.setInverted(RobotConstants.Shooter.FLYWHEEL_REVERSED);
    }

    public void setHoodPos(double angle) {
        hoodSwaper.set(angle);
    }
    /*
    public double getServoAngle() {
        return hoodSwaper.get();
    }

     */

    public double getVelocity() {
        return -flywheel.getCorrectedVelocity();
    }

    public void setSpeed(double speed) {
        flywheel.set(speed);
    }

    public void stopFlywheel() {
        flywheel.stopMotor();
    }
}
