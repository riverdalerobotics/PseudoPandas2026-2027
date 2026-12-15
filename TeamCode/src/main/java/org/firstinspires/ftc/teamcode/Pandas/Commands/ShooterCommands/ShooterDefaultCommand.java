package org.firstinspires.ftc.teamcode.Pandas.Commands.ShooterCommands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Pandas.Subsystems.ShooterSubsystem;

public class ShooterDefaultCommand extends CommandBase {
    ShooterSubsystem shooter;
    double speedToHold;
    public ShooterDefaultCommand(ShooterSubsystem shooter, double speedToHold) {
        this.shooter = shooter;
        addRequirements(shooter);
    }
    public ShooterDefaultCommand(ShooterSubsystem shooter) {
        this.shooter = shooter;
        speedToHold = 0;
        addRequirements(shooter);
    }

    @Override
    public void initialize() {
        super.initialize();
        shooter.stopFlywheel();
    }

    @Override
    public void execute() {
        super.execute();
        shooter.setSpeed(speedToHold);
    }
}
