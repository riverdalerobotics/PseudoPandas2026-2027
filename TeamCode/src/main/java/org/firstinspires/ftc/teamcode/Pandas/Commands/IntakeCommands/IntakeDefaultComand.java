package org.firstinspires.ftc.teamcode.Pandas.Commands.IntakeCommands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Pandas.Subsystems.IntakeSubsystem;

public class IntakeDefaultComand extends CommandBase {
    IntakeSubsystem intake;
    public IntakeDefaultComand(IntakeSubsystem intake) {
        this.intake = intake;
        addRequirements(intake);
    }

    @Override
    public void initialize() {
        super.initialize();

    }

    @Override
    public void execute() {
        super.execute();
        intake.setSpeedSet1(0);
        intake.setSpeedSet2(0);

    }
}
