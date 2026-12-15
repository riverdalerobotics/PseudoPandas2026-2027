package org.firstinspires.ftc.teamcode.Pandas;
import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.seattlesolvers.solverslib.hardware.motors.Motor;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class RobotConstants {
    public final static class Hardware {
        //chassis
        public static final String IMU = "imu";
        public static final String FRONT_RIGHT_WHEEL = "frw";
        public static final String FRONT_LEFT_WHEEL = "flw";
        public static final String BACK_RIGHT_WHEEL = "brw";
        public static final String BACK_LEFT_WHEEL = "blw";

        public static final String OTOS_SENSOR = "otos";

        //shooter
        public static final String FLYWHEEL = "flywheel";
        public static final String HOOD_SWAPER = "hood";

        public static final String LIMELIGHT = "limelight";
        public static final String TURRET = "turret";

        public static final String INTAKE_FIRST_SET = "in1";
        public static final String INTAKE_SECOND_SET = "in2";

        //motor specificatoins
        public static final double MOTOR_TICKS_PER_REVOLUTION = 28;
    }

    /**
     * temporary configurable class for tuning values etc
     */
    @Configurable()
    public static class Control {
        public static volatile double TEST_TARGET = 15;
        //velocity coefficients
        public static final double DISTANCE_TO_VELOCITY = 0;
        public static volatile double kP = 0.000493;
        public static volatile double kI = 0;
        public static volatile double kD = 0;
        public static volatile double kV = 0.001255;
        //servo
        public static volatile double SERVO_TARGET_ANGLE = 0;
    }

    public static class Chassis {
        //speed modifiers as %
        public static final double MAX_SPEED = 1;//can be changed for more cautious environments
        public static final double TURN_SPEED = 1;

        public static final double SLOW_MODE_SPEED = 0.3;

        //directions for regular field oriented method in parent class
        public static final boolean FRONT_RIGHT_IS_REVERSED = true;
        public static final boolean FRONT_LEFT_IS_REVERSED = true;
        public static final boolean BACK_RIGHT_IS_REVERSED = true;
        public static final boolean BACK_LEFT_IS_REVERSED = false;

        //motor specifications
        public static final double GEAR_RATIO = 1;// should be changed
        public static final double WHEEL_TICKS_PER_REVOLUTION = Hardware.MOTOR_TICKS_PER_REVOLUTION  * GEAR_RATIO;
        //OTOS
        //offset (NEGATIVE-POSITIVE): left-right, back-forward, clockwise-anticlockwise
        public static final SparkFunOTOS.Pose2D OFFSET = new SparkFunOTOS.Pose2D(0,0,180);
        public static final DistanceUnit LINEAR_DISTANCE_UNIT = DistanceUnit.MM;
        public static final AngleUnit ANGULAR_UNIT = AngleUnit.DEGREES;
    }

    @Configurable
    public static class Shooter {
        //velocity coefficients
        public static final double SHOOT_VELOCITY = 1000; //Tuned PID technically makes this 1800 but 1800 works really well so keep this for now
        public static final double DISTANCE_TO_SPEED = 0;//target distance to required rpm conversion factor
        public static final double FLYWHEEL_VELOCITY_TOLERANCE = 10;//in rpm
        public static volatile double FLYWHEEL_kP = 0.0006;
        public static volatile double FLYWHEEL_kI = 0;
        public static volatile double FLYWHEEL_kD = 0;
        public static volatile double FLYWHEEL_kV = 0.001;
        public static final PIDFCoefficients FLYWHEEL_COEFFICIENTS= new PIDFCoefficients(FLYWHEEL_kP, FLYWHEEL_kI, FLYWHEEL_kD, FLYWHEEL_kV);
        //hood currently unused
        public static final double MIN_HOOD_ANGLE = 0;
        public static final double MAX_HOOD_ANGLE = 360;
        public static final double BACK_HOOD_ANGLE = 0;
        public static final double FORWARD_TURRET_ANGLE = 0;
        public static final double HOOD_REST_POSITION = FORWARD_TURRET_ANGLE;
        //flywheel specifications
        public static final double FLYWHEEL_GEAR_RATIO = 1;
        public static final double FLYWHEEL_TICKS_PER_REVOLUTION = Hardware.MOTOR_TICKS_PER_REVOLUTION * FLYWHEEL_GEAR_RATIO;
        public static final boolean FLYWHEEL_REVERSED = false;
        public static final Motor.ZeroPowerBehavior DEFAULT_BEHAVIOR = Motor.ZeroPowerBehavior.FLOAT;
        //turret
        public static final int[] BLUE_GARDEN_SIDE_HIVE_PIPELINE = {2, 0};  //blue first index
        public static final int[] BLUE_PARK_SIDE_HIVE_PIPELINE = {3, 1};    //blue first index

        /**
         * Number of previous tx measurements used to get a smoother reading.
         * This should be as low as possible since delay causes massive overshoot
         */
        public static final int LAST_RESULTS_AVERAGED = 2;
        public static final boolean TURRET_REVERSED = true;
        /**
         * Decimal value of a full rotation. (i.e. 0.2 = 1/5 of a rotation)
         */
        public static volatile double TURRET_RANGE_IN_ROTATIONS = (double)(100 * 2)/360;  //100 degrees in both directions converted to degrees
        public static volatile double TURRET_GEAR_RATIO = 100./(32);
        public static volatile double TURRET_SERVO_RANGE = TURRET_RANGE_IN_ROTATIONS * TURRET_GEAR_RATIO;   //maximum degrees available in degrees
        public static volatile double TURRET_FORWARD_OFFSET = TURRET_SERVO_RANGE /2 - 0;   //forward position from 0 pos in degrees
        public static volatile double TURRET_START_OFFSET = TURRET_FORWARD_OFFSET;  //initialize posiiton from 0 pos in degrees
        public static volatile double MAX_TURRET_POSITION = (TURRET_RANGE_IN_ROTATIONS * 360)/2; //in degrees
        public static volatile double MIN_TURRET_POSITION = -MAX_TURRET_POSITION; //in degrees
        public static volatile double TURRET_TOLERANCE = 20;
        public static volatile double TURRET_kP = 0.0002;
        public static volatile double TURRET_kI = 0;
        public static volatile double TURRET_kD = 0;
        public static volatile double TURRET_kV = 0;
        public static final PIDFCoefficients TURRET_COEFFICIENTS = new PIDFCoefficients(TURRET_kP, TURRET_kI, TURRET_kD, TURRET_kV);
    }

    public static class Intake {
        public static final Motor.ZeroPowerBehavior DEFAULT_BEHAVOIR = Motor.ZeroPowerBehavior.BRAKE;

        public static volatile boolean SET_ONE_IS_INVERTED = false;
        public static volatile boolean SET_TWO_IS_INVERTED = true;
    }

    public static class Physical {
        public static final double MM_TO_INCH = 0.03937;    //probably going to be unused

        public static final double ROBOT_WEIGHT = 15;     //in kilograms

        //robot dimensions
        public static final double ROBOT_WIDTH = 0;     //left to right
        public static final double ROBOT_LENGTH = 0;    //front to back
        public static final double ROBOT_HEIGHT = 0;    //top to bottom

        //drive train specifications (milimeters)
        public static final double WHEEL_DIAMETER = 0;
        public static final double WHEEL_BASE = 0;              // front edge of front to back edge of back wheel
        public static final double ROBOT_TRACK_WIDTH = 312.498; //center left wheel to center right wheel

        //calculated
        public static final double WHEEL_CIRCUMFERENCE = WHEEL_DIAMETER * Math.PI;
        public static final double TICKS_PER_MM = WHEEL_CIRCUMFERENCE * Chassis.WHEEL_TICKS_PER_REVOLUTION;
    }

    //unsure if this is needed
    public enum PathState {

    }

    public enum OtosDirections {
        X,
        Y,
        HEADING
    }

    public enum TurretModes {
        APRIL_TAG_AIM,
        MANUAL
    }

    public static int getBlueIndex() {
        return 0;
    }

    public static int getRedIndex() {
        return 1;
    }

    /*
    clamps value between min and max
    */
    public static double clamp(double val, double min, double max) {
        return Math.max(min, Math.min(max, val));
    }
}
