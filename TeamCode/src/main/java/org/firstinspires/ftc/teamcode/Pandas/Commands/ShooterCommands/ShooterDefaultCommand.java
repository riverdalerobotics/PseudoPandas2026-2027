package org.firstinspires.ftc.teamcode.Pandas.Commands.ShooterCommands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Pandas.Subsystems.ShooterSubsystem;

public class ShooterDefaultCommand extends CommandBase {
    ShooterSubsystem shooter;
    double servoAngle;
    public ShooterDefaultCommand(ShooterSubsystem shooter, double servoDefaultAngle) {
        this.shooter = shooter;
        servoAngle = servoDefaultAngle;
        addRequirements(shooter);
    }

    @Override
    public void initialize() {
        super.initialize();
        shooter.stopFlywheel();
        //shooter.setHoodPos(servoAngle);
    }

    @Override
    public void execute() {
        super.execute();
        shooter.stopFlywheel();
//        shooter.setHoodPos(servoAngle);
    }
}
