package org.firstinspires.ftc.teamcode.Pandas.Commands.TurretCommands;

import com.seattlesolvers.solverslib.command.CommandBase;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

import org.firstinspires.ftc.teamcode.Pandas.Subsystems.TurretSubsystem;

/**
 * Is technically locking to face forward.
 * Will make it follow operator right joystick angle and use IMU to make field oriented.
 * Will make it only lock forward when operator joystick within set tolerance of zero pos.
 * Aim command will take over so no need to account for aiming here.
 */
public class TurretHoldPosDefaultCommnad extends CommandBase {
    TurretSubsystem turret;
    public TurretHoldPosDefaultCommnad(TurretSubsystem turret, GamepadEx operator) {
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
        turret.setAngle(0);
    }
}
