package org.firstinspires.ftc.teamcode.Pandas.Subsystems;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.drivebase.MecanumDrive;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Pandas.RobotConstants;

public class ChassisSubsystem extends SubsystemBase {
    MecanumDrive mecDrive;
    IMU imu;

    MotorEx frontRight, frontLeft, backRight, backLeft;

    public ChassisSubsystem(HardwareMap hwMap) {
        frontRight = new MotorEx(hwMap, RobotConstants.Hardware.FRONT_RIGHT_WHEEL);
        frontLeft = new MotorEx(hwMap, RobotConstants.Hardware.FRONT_LEFT_WHEEL);
        backRight = new MotorEx(hwMap, RobotConstants.Hardware.BACK_RIGHT_WHEEL);
        backLeft = new MotorEx(hwMap, RobotConstants.Hardware.BACK_LEFT_WHEEL);

        imu = hwMap.get(IMU.class, RobotConstants.Hardware.IMU);
        RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);
        imu.initialize(new IMU.Parameters(RevOrientation));

        mecDrive = new MecanumDrive(frontLeft, frontRight, backLeft, backRight);

        frontRight.setInverted(RobotConstants.Chassis.FRONT_RIGHT_IS_REVERSED);
        frontLeft.setInverted(RobotConstants.Chassis.FRONT_LEFT_IS_REVERSED);
        backRight.setInverted(RobotConstants.Chassis.BACK_RIGHT_IS_REVERSED);
        backLeft.setInverted(RobotConstants.Chassis.BACK_LEFT_IS_REVERSED);
        stationaryBreak();

    }

    public void setZeroPowerBehavior(Motor.ZeroPowerBehavior behavior) {
        frontRight.setZeroPowerBehavior(behavior);
        frontLeft.setZeroPowerBehavior(behavior);
        backRight.setZeroPowerBehavior(behavior);
        backLeft.setZeroPowerBehavior(behavior);
    }

    public void stationaryBreak() {
        setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
    }

    public void floatBreak() {
        setZeroPowerBehavior(Motor.ZeroPowerBehavior.FLOAT);
    }

    public IMU getImu() {
        return imu;
    }

    public void driveFieldOriented(double forward, double strafe, double turn) {
        mecDrive.driveFieldCentric(strafe, forward, turn, imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES));
    }

    public void testWheel(double speed) {
        frontRight.set(speed);
    }

    /*
    for later:
    might make robot face direction of joystick instead of turning with power RIGHT_STICK_X
     */
//    public void driveFieldOrientedTurnBerring(double forward, double strafe, double turn) {
//        mecDrive.driveFieldCentric(forward, strafe, turn, imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES));
//    }
}