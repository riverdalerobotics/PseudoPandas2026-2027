package org.firstinspires.ftc.teamcode.Pandas.Commands.ShooterCommands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Pandas.Subsystems.ShooterSubsystem;

/**
 * Command for testing purposes. Sets raw power instead of set speed.
 */
public class ShooterRawPowerCommand extends CommandBase {
    double power;
    ShooterSubsystem shooter;
    public ShooterRawPowerCommand(ShooterSubsystem shooter, double power) {
        this.power = power;
        this.shooter = shooter;
        addRequirements(shooter);
    }

    @Override
    public void initialize() {
        super.initialize();
        shooter.setSpeed(power);
    }

    @Override
    public boolean isFinished() {
        return super.isFinished();
    }
}
