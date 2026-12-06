package org.firstinspires.ftc.teamcode.Pandas.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;

import org.firstinspires.ftc.teamcode.Pandas.RobotConstants;

public class IntakeSubsystem extends SubsystemBase {
    MotorEx motorSet1;
    MotorEx motorSet2;
    public IntakeSubsystem(HardwareMap hwMap) {
        motorSet1 = new MotorEx(hwMap, RobotConstants.Hardware.INTAKE_FIRST_SET);
        motorSet2 = new MotorEx(hwMap, RobotConstants.Hardware.INTAKE_SECOND_SET);
        motorSet1.setZeroPowerBehavior(RobotConstants.Intake.DEFAULT_BEHAVOIR);
        motorSet2.setZeroPowerBehavior(RobotConstants.Intake.DEFAULT_BEHAVOIR);

        motorSet1.setRunMode(Motor.RunMode.RawPower);
        motorSet2.setRunMode(Motor.RunMode.RawPower);
        motorSet1.setInverted(RobotConstants.Intake.SET_ONE_IS_INVERTED);
        motorSet2.setInverted(RobotConstants.Intake.SET_TWO_IS_INVERTED);
    }

    public void setSpeedSet1(double speed) {
        motorSet1.set(speed);
    }

    public void setSpeedSet2(double speed) {
        motorSet2.set(speed);
    }
}
