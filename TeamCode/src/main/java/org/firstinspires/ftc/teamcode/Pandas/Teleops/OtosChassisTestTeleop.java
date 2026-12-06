package org.firstinspires.ftc.teamcode.Pandas.Teleops;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;

import org.firstinspires.ftc.teamcode.Pandas.Commands.ChassisCommands.ChassisDefaultCommand;
import org.firstinspires.ftc.teamcode.Pandas.Oi;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.ChassisSubsystem;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.ChassisSubsystemOTOS;

@TeleOp(group = "tests", name = "pandasOtosTestWithDrive")
public class OtosChassisTestTeleop extends ChassisTestTeleop {
    String[] directionTags = {"X: ", "Y: ", "H: "};
    double[] positionValues;


    @Override
    public void initialize() {
        oi = new Oi(new GamepadEx(gamepad1), new GamepadEx(gamepad2));
        chassis = new ChassisSubsystemOTOS(hardwareMap);
        register(chassis);
        chassis.setDefaultCommand(new ChassisDefaultCommand(chassis, oi));
    }

    @Override
    public void run() {
        super.run();
        positionValues = ((ChassisSubsystemOTOS)chassis).getPositionValues();
        for (int i = 0; i < directionTags.length; i++) {
            telemetry.addData(directionTags[i], positionValues[i]);
        }

        telemetry.addData("x: ", ((ChassisSubsystemOTOS)chassis).otos.getPosition().x);
        telemetry.addData("y: ", ((ChassisSubsystemOTOS)chassis).otos.getPosition().y);
        telemetry.addData("h: ", ((ChassisSubsystemOTOS)chassis).otos.getPosition().h);

        telemetry.addData("fwd: ", oi.driveValues()[0]);
        telemetry.addData("strafe: ", oi.driveValues()[1]);
        telemetry.addData("turn: ", oi.driveValues()[2]);
        telemetry.update();
    }
}
