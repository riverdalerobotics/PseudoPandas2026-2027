package org.firstinspires.ftc.teamcode.Pandas.Commands.TurretCommands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Pandas.RobotConstants;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.TurretSubsystem;

public class TurretHoldSpecifiedPosDefaultComand extends CommandBase {
    TurretSubsystem turretSub;

    public TurretHoldSpecifiedPosDefaultComand(TurretSubsystem turretSub) {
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
        turretSub.setAngle(RobotConstants.Control.SERVO_TARGET_ANGLE);
    }
}
