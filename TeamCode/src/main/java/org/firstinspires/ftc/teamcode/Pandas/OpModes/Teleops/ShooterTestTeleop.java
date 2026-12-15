package org.firstinspires.ftc.teamcode.Pandas.OpModes.Teleops;

import com.bylazar.configurables.GlobalConfigurables;
import com.bylazar.configurables.Plugin;
import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.configurables.variables.generics.GenericField;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.command.button.GamepadButton;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

import org.firstinspires.ftc.teamcode.Pandas.Commands.IntakeCommands.IntakeDefaultComand;
import org.firstinspires.ftc.teamcode.Pandas.Commands.IntakeCommands.IntakeSetPower;
import org.firstinspires.ftc.teamcode.Pandas.Commands.ShooterCommands.RevToVelocityCommand;
import org.firstinspires.ftc.teamcode.Pandas.Commands.ShooterCommands.ShooterDefaultCommand;
import org.firstinspires.ftc.teamcode.Pandas.Commands.TurretCommands.TurretHoldPosDefaultCommnad;
import org.firstinspires.ftc.teamcode.Pandas.Commands.TurretCommands.TurretHoldSpecifiedPosDefaultComand;
import org.firstinspires.ftc.teamcode.Pandas.RobotConstants;
import org.firstinspires.ftc.teamcode.Pandas.Oi;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.ShooterSubsystem;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.TurretSubsystem;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;


@Configurable
@TeleOp(group = "tests", name = "pandasShooterTest")
public class ShooterTestTeleop extends CommandOpMode {
    Oi oi;
    ShooterSubsystem shooterSub;
    TurretSubsystem turretSub;
    IntakeSubsystem intakeSub;

    TelemetryManager panelsTelemetry;
    GamepadEx driver, operator;

    Button aim, rev, in1, in2, out1, out2;

    @Override
    public void initialize() {
        panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();

        // Bind Panels to the classes used by this running OpMode.
        bindPanelsClass(ShooterTestTeleop.class);
        bindPanelsClass(RobotConstants.Control.class);

        Plugin.INSTANCE.setInitialAFieldsMap(
                Plugin.INSTANCE.getAllFieldsMap());

        // Publish the replacement field IDs to connected browsers.
        Plugin.INSTANCE.send(
                "configurables",
                Plugin.INSTANCE.getAllFieldsMap());

        // Subsystems
        driver = new GamepadEx(gamepad1);
        operator = new GamepadEx(gamepad2);

        aim = new GamepadButton(operator, GamepadKeys.Button.LEFT_BUMPER);
        rev = new GamepadButton(operator, GamepadKeys.Button. B);
        in1 = new GamepadButton(operator, GamepadKeys.Button.DPAD_DOWN);
        in2 = new GamepadButton(operator, GamepadKeys.Button.X);
        out1 = new GamepadButton(operator, GamepadKeys.Button.DPAD_UP);
        out2 = new GamepadButton(operator, GamepadKeys.Button.Y);
        shooterSub = new ShooterSubsystem(hardwareMap);
        turretSub = new TurretSubsystem(hardwareMap);
        intakeSub = new IntakeSubsystem(hardwareMap);
        register(shooterSub);
        register(turretSub);
        register(intakeSub);
        shooterSub.setDefaultCommand(new ShooterDefaultCommand(shooterSub));
        turretSub.setDefaultCommand(new TurretHoldSpecifiedPosDefaultComand(turretSub));
        intakeSub.setDefaultCommand(new IntakeDefaultComand(intakeSub));



        rev.whileHeld(new RevToVelocityCommand(shooterSub, RobotConstants.Control.TEST_TARGET));
        in1.whileHeld(new IntakeSetPower(intakeSub, 1, 0));
        in2.whileHeld(new IntakeSetPower(intakeSub,  0, 1));
        out1.whileHeld(new IntakeSetPower(intakeSub, -1, 0));
        out2.whileHeld(new IntakeSetPower(intakeSub, 0, -1));
    }

    @Override
    public void run() {
        super.run();

        panelsTelemetry.addData("Target angle: ", RobotConstants.Control.SERVO_TARGET_ANGLE);
        panelsTelemetry.addData("Actual RPM ", shooterSub.getVelocity());
        panelsTelemetry.addData("Test target RPM ", RobotConstants.Control.TEST_TARGET);

        panelsTelemetry.addData("tx: ", turretSub.getTx());
        panelsTelemetry.addData("target: ", turretSub.getTarget());
        panelsTelemetry.addData("turret pos: ", turretSub.getPos());
        panelsTelemetry.update(telemetry);
    }

    // Workaround for the class-reference mismatch in our Panels 1.0.5 setup.
    private void bindPanelsClass(Class<?> liveClass) {
        String className = liveClass.getName();

        GlobalConfigurables globals = GlobalConfigurables.INSTANCE;
        Plugin plugin = Plugin.INSTANCE;

        // Remove registrations for other loaded copies of this class.
        globals.getJvmFields().removeIf(entry ->
                entry.getReference().getDeclaringClass().getName()
                        .equals(className));

        globals.getFieldsMap().entrySet().removeIf(entry -> {
            Field ref = entry.getValue().getRef();

            return ref != null
                    && ref.getDeclaringClass().getName().equals(className);
        });

        plugin.getAllFields().removeIf(entry ->
                className.equals(entry.getClassName()));

        // Register public, mutable static fields from the live class.
        for (Field field : liveClass.getDeclaredFields()) {
            int modifiers = field.getModifiers();

            if (!Modifier.isPublic(modifiers)
                    || !Modifier.isStatic(modifiers)
                    || Modifier.isFinal(modifiers)) {
                continue;
            }

            GenericField entry = new GenericField(className, field);

            globals.getJvmFields().add(entry);
            plugin.getAllFields().add(entry.getToJsonType());
        }
    }
}