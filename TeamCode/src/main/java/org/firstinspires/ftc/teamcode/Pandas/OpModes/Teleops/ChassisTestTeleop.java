package org.firstinspires.ftc.teamcode.Pandas.OpModes.Teleops;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

import org.firstinspires.ftc.teamcode.Pandas.Commands.ChassisCommands.ChassisDefaultCommand;
import org.firstinspires.ftc.teamcode.Pandas.Oi;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.ChassisSubsystem;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.ChassisSubsystemOTOS;

@TeleOp(group = "tests", name = "pandasChassisTest")
public class ChassisTestTeleop extends CommandOpMode {
    ChassisSubsystem chassis;
    Oi oi;

    @Override
    public void initialize() {
        oi = new Oi(new GamepadEx(gamepad1), new GamepadEx(gamepad2));
        chassis = new ChassisSubsystem(hardwareMap);
        register(chassis);
        chassis.setDefaultCommand(new ChassisDefaultCommand(chassis, oi.getDriver()));
    }

    @Override
    public void run() {
        super.run();


        telemetry.addData("speed: ", oi.driveValues()[0]);
        telemetry.addData("strafe: ", oi.driveValues()[1]);
        telemetry.addData("turn", oi.driveValues()[2]);
        telemetry.addData("gampepad left y", gamepad1.left_stick_y);
        telemetry.update();
    }
}
