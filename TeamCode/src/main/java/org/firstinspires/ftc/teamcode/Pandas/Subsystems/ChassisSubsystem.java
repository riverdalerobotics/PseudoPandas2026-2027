/*package org.firstinspires.ftc.teamcode.Pandas.Subsystems;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.drivebase.MecanumDrive;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Pandas.Constants;

public class ChassisSubsystem extends SubsystemBase {
    MecanumDrive mecDrive;
    IMU imu;
    MotorEx frontRight, frontLeft, backRight, backLeft;

    public ChassisSubsystem(HardwareMap hwMap) {
        frontRight = new MotorEx(hwMap, Constants.Hardware.FRONT_RIGHT_WHEEL);
        frontLeft = new MotorEx(hwMap, Constants.Hardware.FRONT_LEFT_WHEEL);
        backRight = new MotorEx(hwMap, Constants.Hardware.BACK_RIGHT_WHEEL);
        backLeft = new MotorEx(hwMap, Constants.Hardware.BACK_LEFT_WHEEL);

        imu = hwMap.get(IMU.class, Constants.Hardware.IMU);
        RevHubOrientationOnRobot RevOrientation = new RevHubOrientationOnRobot(
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD);
        imu.initialize(new IMU.Parameters(RevOrientation));

        mecDrive = new MecanumDrive(frontLeft, frontRight, backLeft, backRight);
    }

    public void driveFieldOriented(double forward, double strafe, double turn) {
        mecDrive.driveFieldCentric(forward, strafe, turn, imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES));
    }
    /*
    for later:
    might make robot face direction of joystick instead of turning with power RIGHT_STICK_X
     */
//    public void driveFieldOrientedTurnBerring(double forward, double strafe, double turn) {
//        mecDrive.driveFieldCentric(forward, strafe, turn, imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES));
//    }
//}