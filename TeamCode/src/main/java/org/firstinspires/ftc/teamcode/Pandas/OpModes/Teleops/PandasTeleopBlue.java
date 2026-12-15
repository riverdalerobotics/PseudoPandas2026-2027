package org.firstinspires.ftc.teamcode.Pandas.OpModes.Teleops;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.command.button.GamepadButton;
import com.seattlesolvers.solverslib.command.button.Trigger;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.Pandas.Commands.ChassisCommands.ChassisDefaultCommand;
import org.firstinspires.ftc.teamcode.Pandas.Commands.ChassisCommands.ChassisResetOtosCommand;
import org.firstinspires.ftc.teamcode.Pandas.Commands.IntakeCommands.IntakeDefaultComand;
import org.firstinspires.ftc.teamcode.Pandas.Commands.IntakeCommands.IntakeSetPower;
import org.firstinspires.ftc.teamcode.Pandas.Commands.ShooterCommands.RevToVelocityCommand;
import org.firstinspires.ftc.teamcode.Pandas.Commands.ShooterCommands.ShooterDefaultCommand;
import org.firstinspires.ftc.teamcode.Pandas.Commands.ShooterCommands.ShooterRawPowerCommand;
import org.firstinspires.ftc.teamcode.Pandas.Commands.TurretCommands.SetPipelineCommand;
import org.firstinspires.ftc.teamcode.Pandas.Commands.TurretCommands.TurretHoldPosDefaultCommnad;
import org.firstinspires.ftc.teamcode.Pandas.Commands.TurretCommands.TurretLimelightAimCommand;
import org.firstinspires.ftc.teamcode.Pandas.RobotConstants;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.ChassisSubsystemOTOS;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.ShooterSubsystem;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.TurretSubsystem;

import java.util.List;

@TeleOp(name = "Red Main Teleop", group = "scoring opModes")
public class PandasTeleopBlue extends CommandOpMode {
    IntakeSubsystem intake;
    ShooterSubsystem shooter;
    TurretSubsystem turret;
    ChassisSubsystemOTOS chassis;

    Button in1, in2, out1, out2, revShooter, aim, power50, parkSideTarget, gardenSideTarget;
    Trigger resetPos;
    GamepadEx driver, operator;

    List<Command> sCmds;

    int teamColourIndex = -1;

    @Override
    public void initialize() {
        setTeam();
        //create subsystems
        intake = new IntakeSubsystem(hardwareMap);
        shooter = new ShooterSubsystem(hardwareMap);
        chassis = new ChassisSubsystemOTOS(hardwareMap);
        turret = new TurretSubsystem(hardwareMap);
        driver = new GamepadEx(gamepad1);
        operator = new GamepadEx(gamepad2);

        //register & set default commands
        register(intake, shooter, chassis, turret);
        intake.setDefaultCommand(new IntakeDefaultComand(intake));
        shooter.setDefaultCommand(new ShooterDefaultCommand(shooter));
        chassis.setDefaultCommand(new ChassisDefaultCommand(chassis, driver));
        turret.setDefaultCommand(new TurretHoldPosDefaultCommnad(turret, operator));

        //set buttons & triggers
        //driver buttons

        //operator buttons
        in1 = new GamepadButton(operator, GamepadKeys.Button.A);
        in2 = new GamepadButton(operator, GamepadKeys.Button.X);
        out1 = new GamepadButton(operator, GamepadKeys.Button.B);
        out2 = new GamepadButton(operator, GamepadKeys.Button.Y);
        revShooter = new GamepadButton(operator, GamepadKeys.Button.RIGHT_BUMPER);
        aim = new GamepadButton(operator, GamepadKeys.Button.LEFT_BUMPER);

        parkSideTarget = new GamepadButton(operator, GamepadKeys.Button.DPAD_DOWN);
        gardenSideTarget = new GamepadButton(operator, GamepadKeys.Button.DPAD_UP);

        power50 = new GamepadButton(operator, GamepadKeys.Button.DPAD_LEFT);

        //this Trigger kinda has a stupid number of things that need to be pressed, but it should also never need to be used
        //may make it easier to trigger or only require one person; two buttons on one controller should be safe enough
        resetPos = new GamepadButton(driver, GamepadKeys.Button.LEFT_STICK_BUTTON)
                .and(new GamepadButton(driver, GamepadKeys.Button.RIGHT_STICK_BUTTON))
                .and(new GamepadButton(operator, GamepadKeys.Button.LEFT_STICK_BUTTON));

        //begin binding buttons to commands
        //intake & transfer
        //could probably be more efficient if I made different subsystems for them
        in1.whenHeld(new IntakeSetPower(intake, 1, 0));
        out1.whenHeld(new IntakeSetPower(intake, -1, 0));
        in2.whenHeld(new IntakeSetPower(intake, 0, 1));
        out2.whenHeld(new IntakeSetPower(intake, 0, -1));
        in1.and(in2).whileActiveOnce(new IntakeSetPower(intake, 1, 1));

        //shooter
        revShooter.whileHeld(new RevToVelocityCommand(shooter, RobotConstants.Shooter.SHOOT_VELOCITY));

        power50.whileHeld(new ShooterRawPowerCommand(shooter, 0.5));

        //turret
        aim.whileHeld(new TurretLimelightAimCommand(turret));

        parkSideTarget.whenPressed(new SetPipelineCommand(turret, RobotConstants.Shooter.BLUE_PARK_SIDE_HIVE_PIPELINE[teamColourIndex]));
        gardenSideTarget.whenPressed(new SetPipelineCommand(turret, RobotConstants.Shooter.BLUE_GARDEN_SIDE_HIVE_PIPELINE[teamColourIndex]));

        //chassis
        resetPos.whenActive(new ChassisResetOtosCommand(chassis));
    }

    @Override
    public void run() {
        super.run();
        /*
        sCmds = CommandScheduler.getInstance().getScheduledCommands();
        for (Command cmd: sCmds) {
            telemetry.addData("scheduled commands: ", cmd.getName());
        }
        telemetry.addData("flywheel pid output: ", shooter.getPidController().calculate(shooter.getVelocity(), 1000));
        telemetry.addData("flywehel last set speed: ", shooter.getLastSetSpeed());
        */
        telemetry.addData("Pipeline: ", turret.getPipeline());
        telemetry.addData("", turret.getTy());
        telemetry.addData("tx: ", turret.getTx());
        telemetry.addData("target: ", turret.getTarget());
        /*
        telemetry.addData("turret angle: ", turret.getPos());
        telemetry.addData("Pos X: ", chassis.getOrientation(RobotConstants.OtosDirections.X));
        telemetry.addData("Pos Y: ", chassis.getOrientation(RobotConstants.OtosDirections.Y));
        telemetry.addData("Pos H: ", chassis.getOrientation(RobotConstants.OtosDirections.HEADING));

         */
        telemetry.addData("velocity: ", shooter.getVelocity());
        telemetry.update();
    }

    public void setTeam() {
        this.teamColourIndex = RobotConstants.getBlueIndex();
    }
}
