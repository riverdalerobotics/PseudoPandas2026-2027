package org.firstinspires.ftc.teamcode.Pandas.Commands.ChassisCommands;

import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

import org.firstinspires.ftc.teamcode.Pandas.RobotConstants;
import org.firstinspires.ftc.teamcode.Pandas.Oi;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.ChassisSubsystem;

public class ChassisDefaultCommand extends CommandBase {
    ChassisSubsystem chassis;
    GamepadEx driver;
    public ChassisDefaultCommand(ChassisSubsystem chassis, GamepadEx driver) {
        this.chassis = chassis;
        this.driver = driver;
        addRequirements(chassis);
    }

    @Override
    public void initialize() {
        super.initialize();
        chassis.driveFieldOriented(0,0,0);
    }

    @Override
    public void execute() {
        super.execute();
        double forward = driver.getLeftY() * RobotConstants.Chassis.MAX_SPEED;
        double strafe = driver.getLeftX() * RobotConstants.Chassis.MAX_SPEED;
        double turn = driver.getRightX() * RobotConstants.Chassis.MAX_SPEED * RobotConstants.Chassis.TURN_SPEED;
        chassis.driveFieldOriented(forward, strafe, turn);
    }
}
