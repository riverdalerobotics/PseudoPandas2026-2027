package org.firstinspires.ftc.teamcode.Pandas.Commands.ShooterCommands;

import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.controller.PIDFController;

import org.firstinspires.ftc.teamcode.Pandas.RobotConstants;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.ShooterSubsystem;

public class RevToVelocityCommand extends CommandBase {
    ShooterSubsystem shooter;
    double targetVeolcity;
    PIDFController flywheelPID;

    public RevToVelocityCommand(ShooterSubsystem shooter, double velocity) {
        this.shooter = shooter;
        targetVeolcity = velocity;
        flywheelPID = new PIDFController(new PIDFCoefficients(RobotConstants.Control.kP, RobotConstants.Control.kI, RobotConstants.Control.kD, RobotConstants.Control.kV));
        addRequirements(shooter);
    }

    @Override
    public void initialize() {
        super.initialize();
        flywheelPID.setTolerance(RobotConstants.Shooter.FLYWHEEL_VELOCITY_TOLERANCE);
        flywheelPID.setSetPoint(targetVeolcity);
    }

    @Override
    public void execute() {
        super.execute();
        //clamps calculated value between 0% and 100%
        shooter.setSpeed(RobotConstants.clamp(flywheelPID.calculate(shooter.getVelocity(), targetVeolcity), 0, 1));
    }

    @Override
    public void end(boolean interrupted) {
        super.end(interrupted);

    }

    //Command must be canceled to finish, otherwise it will hold its velocity indefinitely
    /*
    @Override
    public boolean isFinished() {
        return flywheelPID.atSetPoint();
    }
     */
}
