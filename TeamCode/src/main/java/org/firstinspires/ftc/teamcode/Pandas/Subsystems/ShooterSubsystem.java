package org.firstinspires.ftc.teamcode.Pandas.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import org.firstinspires.ftc.teamcode.Pandas.Constants;

public class ShooterSubsystem extends SubsystemBase {
    MotorEx flywheel;
    ServoEx hoodSwaper;

    public ShooterSubsystem (HardwareMap hwMap) {
        flywheel = new MotorEx(hwMap, Constants.Hardware.FLYWHEEL);
        hoodSwaper = new ServoEx(hwMap, Constants.Hardware.HOOD_SWAPER, Constants.Shooter.MIN_ANGLE, Constants.Shooter.MAX_ANGLE);
        //flywheel
        flywheel.setZeroPowerBehavior(Constants.Shooter.DEFAULT_BEHAVIOR);
        flywheel.setInverted(Constants.Shooter.IS_INVERTED);
    }

    public void setHoodPos(double angle) {
        hoodSwaper.set(angle);
    }
    public double getServoAngle() {
        return hoodSwaper.get();
    }

    public double getVelocity() {
        return flywheel.getCorrectedVelocity();
    }

    public void setSpeed(double speed) {
        flywheel.set(speed);
    }

    public void stopFlywheel() {
        flywheel.stopMotor();
    }
}
