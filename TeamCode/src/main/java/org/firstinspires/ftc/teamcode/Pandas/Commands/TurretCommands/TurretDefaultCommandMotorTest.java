package org.firstinspires.ftc.teamcode.Pandas.Commands.TurretCommands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Pandas.Subsystems.TurretSubsystemMotor;

public class TurretDefaultCommandMotorTest extends CommandBase {
    TurretSubsystemMotor turret;
    public TurretDefaultCommandMotorTest(TurretSubsystemMotor turret) {
        this.turret = turret;
        addRequirements(turret);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void execute() {
        super.execute();
        turret.holdAimMotorEx();
    }
}
