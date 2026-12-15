package org.firstinspires.ftc.teamcode.Pandas.OpModes.Teleops;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.command.button.GamepadButton;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.Pandas.Commands.ChassisCommands.ChassisDefaultCommand;
import org.firstinspires.ftc.teamcode.Pandas.Commands.ChassisCommands.ChassisResetOtosCommand;
import org.firstinspires.ftc.teamcode.Pandas.Oi;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.ChassisSubsystemOTOS;

@TeleOp(group = "tests", name = "pandasOtosTestWithDrive")
public class OtosChassisTestTeleop extends ChassisTestTeleop {
    Button resetOtos;
    GamepadEx driver, operator;
    @Override
    public void initialize() {
        driver = new GamepadEx(gamepad1);
        operator = new GamepadEx(gamepad2);
        oi = new Oi(driver, operator);
        chassis = new ChassisSubsystemOTOS(hardwareMap);
        register(chassis);
        chassis.setDefaultCommand(new ChassisDefaultCommand(chassis, oi.getDriver()));

        resetOtos = new GamepadButton(driver, GamepadKeys.Button.B);
    }

    @Override
    public void run() {
        super.run();

        resetOtos.whenHeld(new ChassisResetOtosCommand((ChassisSubsystemOTOS)chassis));
        telemetry.addData("x: ", ((ChassisSubsystemOTOS)chassis).otos.getPosition().x);
        telemetry.addData("y: ", ((ChassisSubsystemOTOS)chassis).otos.getPosition().y);
        telemetry.addData("h: ", ((ChassisSubsystemOTOS)chassis).otos.getPosition().h);
    }
}
