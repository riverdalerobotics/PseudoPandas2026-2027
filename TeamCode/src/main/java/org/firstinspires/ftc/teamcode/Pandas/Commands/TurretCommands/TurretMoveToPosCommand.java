package org.firstinspires.ftc.teamcode.Pandas.Commands.TurretCommands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Pandas.Subsystems.TurretSubsystem;

public class TurretMoveToPosCommand extends CommandBase {
    TurretSubsystem turretSub;
    double pos;

    public TurretMoveToPosCommand(TurretSubsystem turretSub, double pos) {
        this.turretSub = turretSub;
        this.pos = pos;
        addRequirements(turretSub);
    }

    @Override
    public void initialize() {
        super.initialize();
        turretSub.setAngle(pos);
    }

    @Override
    public void execute() {
        super.execute();
    }

    @Override
    public void end(boolean interrupted) {
        super.end(interrupted);
    }

    @Override
    public boolean isFinished() {
        return super.isFinished();
    }
}
