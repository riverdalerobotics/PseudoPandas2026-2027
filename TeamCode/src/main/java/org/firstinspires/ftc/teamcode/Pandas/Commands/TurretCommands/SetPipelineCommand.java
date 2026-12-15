package org.firstinspires.ftc.teamcode.Pandas.Commands.TurretCommands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Pandas.Subsystems.TurretSubsystem;

public class SetPipelineCommand extends CommandBase {
    TurretSubsystem turret;
    int pipeline;

    public SetPipelineCommand(TurretSubsystem turret, int pipeline) {
        this.turret = turret;
        this.pipeline = pipeline;
    }

    @Override
    public void initialize() {
        turret.setPipeline(pipeline);
    }

    @Override
    public boolean isFinished() {
        return true;
    }
}
