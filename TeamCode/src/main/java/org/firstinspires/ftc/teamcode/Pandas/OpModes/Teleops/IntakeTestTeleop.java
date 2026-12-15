package org.firstinspires.ftc.teamcode.Pandas.OpModes.Teleops;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.command.button.GamepadButton;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.Pandas.Commands.IntakeCommands.IntakeDefaultComand;
import org.firstinspires.ftc.teamcode.Pandas.Commands.IntakeCommands.IntakeSetPower;
import org.firstinspires.ftc.teamcode.Pandas.Oi;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.IntakeSubsystem;

@TeleOp(name = "pandasIntakeTest", group = "tests")
public class IntakeTestTeleop extends CommandOpMode {
    IntakeSubsystem intake;
    Button in1, in2, out1, out2;
    GamepadEx driver, operator;

    @Override
    public void initialize() {
        intake = new IntakeSubsystem(hardwareMap);

        driver = new GamepadEx(gamepad1);
        operator = new GamepadEx(gamepad2);
        in1 = new GamepadButton(operator, GamepadKeys.Button.A);
        in2 = new GamepadButton(operator, GamepadKeys.Button.X);
        out1 = new GamepadButton(operator, GamepadKeys.Button.B);
        out2 = new GamepadButton(operator, GamepadKeys.Button.Y);
    }

    @Override
    public void run() {
        super.run();
        in1.whenHeld(new IntakeSetPower(intake, 1, 0));
        out1.whenHeld(new IntakeSetPower(intake, -1, 0));
        in2.whenHeld(new IntakeSetPower(intake, 0, 1));
        out2.whenHeld(new IntakeSetPower(intake, 0, -1));
        in1.and(in2).whileActiveOnce(new IntakeSetPower(intake, 1, 1));

    }
}
