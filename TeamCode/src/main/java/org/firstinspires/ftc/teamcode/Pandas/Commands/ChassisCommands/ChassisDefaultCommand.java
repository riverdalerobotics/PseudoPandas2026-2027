package org.firstinspires.ftc.teamcode.Pandas.Commands.ChassisCommands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Pandas.RobotConstants;
import org.firstinspires.ftc.teamcode.Pandas.Oi;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.ChassisSubsystem;

public class ChassisDefaultCommand extends CommandBase {
    ChassisSubsystem chassis;
    Oi oi;
    public ChassisDefaultCommand(ChassisSubsystem chassis, Oi oi) {
        this.chassis = chassis;
        this.oi = oi;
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
        double forward = oi.driveValues()[0] * RobotConstants.Chassis.MAX_SPEED;
        double strafe = oi.driveValues()[1] * RobotConstants.Chassis.MAX_SPEED;
        double turn = oi.driveValues()[2] * RobotConstants.Chassis.MAX_SPEED * RobotConstants.Chassis.TURN_SPEED;
        chassis.driveFieldOriented(forward, strafe, turn);
    }
}
