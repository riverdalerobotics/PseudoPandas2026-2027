package org.firstinspires.ftc.teamcode.Pandas;
import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.seattlesolvers.solverslib.hardware.motors.Motor;

public class Constants {
    public final static class Hardware {
        //chassis
        public static final String IMU = "imu";
        public static final String FRONT_RIGHT_WHEEL = "frw";
        public static final String FRONT_LEFT_WHEEL = "flw";
        public static final String BACK_RIGHT_WHEEL = "brw";
        public static final String BACK_LEFT_WHEEL = "blw";

        //shooter
        public static final String FLYWHEEL = "flywheel";
        public static final String HOOD_SWAPER = "hood";

        //motor specificatoins
        public static final double MOTOR_TICKS_PER_REVOLUTION = 28;
    }
    @Configurable()
    public static class Control {
        public static volatile double TEST_TARGET = 15;
        //velocity coefficients
        public static final double DISTANCE_TO_VELOCITY = 0;
        public static volatile double kP = 0;
        public static volatile double kI = 0;
        public static volatile double kD = 0;
        public static volatile double kV = 0;
        //servo
        public static volatile double SERVO_TARGET_ANGLE = 0;
    }

    public static class Chassis {
        //speed modifiers
        public static final double MAX_SPEED = 1;//can be changed for more cautious environments
        public static final double TURN_SPEED = 1;
        //motor specifications
        public static final double GEAR_RATIO = 1;// should be changed
        public static final double WHEEL_TICKS_PER_REVOLUTION = Hardware.MOTOR_TICKS_PER_REVOLUTION  * GEAR_RATIO;
    }

    public static class Shooter {
        //velocity coefficients
        public static final double SHOOT_VELOCITY = 0;
        public static final double DISTANCE_TO_SPEED = 0;//target distance to required rpm conversion factor
        public static final double SHOOTER_TOLERANCE = 10;//in rpm
        public static final double kP = 0;
        public static final double kI = 0;
        public static final double kD = 0;
        public static final double kV = 0;
        public static final PIDFCoefficients FLYWHEEL_COEFFICIENTS= new PIDFCoefficients(kP, kI, kD, kV);
        //hood
        public static final double MIN_ANGLE = 0;
        public static final double MAX_ANGLE = 360;
        public static final double BACK_ANGLE = 0;
        public static final double FORWARD_ANGLE = 0;
        //motor specifications
        public static final double GEAR_RATIO = 1;
        public static final double FLYWHEEL_TICKS_PER_REVOLUTION = Hardware.MOTOR_TICKS_PER_REVOLUTION * GEAR_RATIO;
        public static final boolean IS_INVERTED = false;
        public static final Motor.ZeroPowerBehavior DEFAULT_BEHAVIOR = Motor.ZeroPowerBehavior.BRAKE;
    }

    public static class Physical {
        public static final double MM_TO_INCH = 0.03937;

        //robot dimensions
        public static final double ROBOT_WIDTH = 0;//left to right
        public static final double ROBOT_LENGTH = 0;//front to back
        public static final double ROBOT_HEIGHT = 0;//top to bottom

        //drive train specifications (milimeters)
        public static final double WHEEL_DIAMETER = 0;
        public static final double WHEEL_BASE = 0;// front edge of front to back edge of back wheel
        public static final double ROBOT_TRACK_WIDTH = 312.498;//center left wheel to center right wheel

        //calculated
        public static final double WHEEL_CIRCUMFERENCE = WHEEL_DIAMETER * Math.PI;
        public static final double TICKS_PER_MM = WHEEL_CIRCUMFERENCE * Chassis.WHEEL_TICKS_PER_REVOLUTION;
    }

    /*
    clamps value between min and max
    */
    public static double clamp(double val, double min, double max) {
        return Math.max(min, Math.min(max, val));
    }
}
