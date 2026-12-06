package org.firstinspires.ftc.teamcode.Pandas.Subsystems;

import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Pandas.RobotConstants;

/**
 * child class of other chassis subsystem out of laziness. This class uses OTOS Sensor
 *
 * otos x and y posiiton is negative, so idk just account for that later if needed.
 */
public class ChassisSubsystemOTOS extends ChassisSubsystem {
    public SparkFunOTOS otos;
    SparkFunOTOS.Pose2D pos;

    public ChassisSubsystemOTOS(HardwareMap hwMap) {
        super(hwMap);
        otos = hwMap.get(SparkFunOTOS.class, RobotConstants.Hardware.OTOS_SENSOR);

        //set units
        otos.setLinearUnit(RobotConstants.Chassis.LINEAR_DISTANCE_UNIT);
        otos.setAngularUnit(RobotConstants.Chassis.ANGULAR_UNIT);

        otos.setLinearScalar(1);
        otos.setAngularScalar(1);

        otos.setOffset(RobotConstants.Chassis.OFFSET);

        resetPosition();


        //ensure no null value
        pos = otos.getPosition();
    }

    @Override
    public void periodic() {
        super.periodic();
        //constantly have new value of OTOS
        pos = otos.getPosition();
    }

    public void resetPosition() {
        otos.resetTracking();
    }

    public void calibrateImu() {
        otos.calibrateImu();
    }

    public SparkFunOTOS.Pose2D getPos() {
        return pos;
    }

    /**
     * Gets imu orientation using enum constant from axis argument.
     * By default, method returns heading
     *
     * @param axis OtosDirection constant value that determines the orientation returned.
     * @return value asked for via parameter, by default is orientation
     */
    public double getOrientation(RobotConstants.OtosDirections axis) {
        switch (axis) {
            case X:
                return pos.x;
            case Y:
                return pos.y;
            default:
                return pos.h;
        }
    }

    public double[] getPositionValues() {
        return new double[] {pos.x, pos.y, pos.h};
    }

    @Override
    public void driveFieldOriented(double forward, double strafe, double turn) {
        super.mecDrive.driveFieldCentric(strafe, forward, turn, pos.h);
    }

    /*
    for later:
    might make robot face direction of joystick instead of turning with power RIGHT_STICK_X
     */
//    public void driveFieldOrientedTurnBerring(double forward, double strafe, double turn) {
//        mecDrive.driveFieldCentric(forward, strafe, turn, imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES));
//    }
}