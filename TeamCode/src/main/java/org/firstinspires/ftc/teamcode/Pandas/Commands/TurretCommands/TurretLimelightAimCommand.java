package org.firstinspires.ftc.teamcode.Pandas.Commands.TurretCommands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Pandas.RobotConstants;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.TurretSubsystem;

public class TurretLimelightAimCommand extends CommandBase {
    TurretSubsystem turretSub;


    public TurretLimelightAimCommand(TurretSubsystem turretSub) {
        this.turretSub = turretSub;

        addRequirements(turretSub);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void execute() {
        super.execute();
        turretSub.setAngle(turretSub.getPos() + turretSub.getTarget() * RobotConstants.Shooter.TURRET_kP);
    }

    @Override
    public void end(boolean interrupted) {
        super.end(interrupted);
    }

    @Override
    public boolean isFinished() {
        return turretSub.getTarget() < RobotConstants.Shooter.TURRET_TOLERANCE;
    }
}
