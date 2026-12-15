package org.firstinspires.ftc.teamcode.Pandas.OpModes.Teleops;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.command.button.GamepadButton;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.Pandas.Commands.TurretCommands.TurretHoldPosDefaultCommnad;
import org.firstinspires.ftc.teamcode.Pandas.Commands.TurretCommands.TurretLimelightAimCommand;
import org.firstinspires.ftc.teamcode.Pandas.Commands.TurretCommands.TurretMoveToPosCommand;
import org.firstinspires.ftc.teamcode.Pandas.RobotConstants;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.TurretSubsystem;

@TeleOp(name = "pandasTurretTest", group = "tests")
public class TurretTestTeleop extends CommandOpMode {
    Button pos1, pos2, aim;
    GamepadEx operator;
    TurretSubsystem turretSub;

    @Override
    public void initialize() {
        operator = new GamepadEx(gamepad2);
        pos1 = new GamepadButton(operator, GamepadKeys.Button.DPAD_RIGHT);
        pos2 = new GamepadButton(operator, GamepadKeys.Button.DPAD_LEFT);
        aim = new GamepadButton(operator, GamepadKeys.Button.RIGHT_BUMPER);

        turretSub = new TurretSubsystem(hardwareMap);
        register(turretSub);
        turretSub.setDefaultCommand(new TurretHoldPosDefaultCommnad(turretSub, operator));
    }

    @Override
    public void run() {
        super.run();
        pos1.whileHeld(new TurretMoveToPosCommand(turretSub, RobotConstants.Shooter.TURRET_FORWARD_OFFSET/2));
        pos2.whileHeld(new TurretMoveToPosCommand(turretSub, -RobotConstants.Shooter.TURRET_FORWARD_OFFSET));

        aim.whileHeld(new TurretLimelightAimCommand(turretSub));
        telemetry.addData("tx: ", turretSub.getTx());
        telemetry.addData("target: ", turretSub.getTarget());
        telemetry.addData("turret pos: ", turretSub.getPos());
        telemetry.update();
    }
}
