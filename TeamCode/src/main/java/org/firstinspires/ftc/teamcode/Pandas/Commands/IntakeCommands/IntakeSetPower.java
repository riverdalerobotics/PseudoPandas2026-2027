package org.firstinspires.ftc.teamcode.Pandas.Commands.IntakeCommands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Pandas.Subsystems.IntakeSubsystem;

public class IntakeSetPower extends CommandBase {
    IntakeSubsystem intake;
    double power1, power2;
    public IntakeSetPower(IntakeSubsystem intake, double power1, double power2) {
        this.intake = intake;
        this.power1 = power1;
        this.power2 = power2;
        addRequirements(intake);
    }

    @Override
    public void initialize() {
        super.initialize();
        intake.setSpeedSet1(power1);
        intake.setSpeedSet2(power2);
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
