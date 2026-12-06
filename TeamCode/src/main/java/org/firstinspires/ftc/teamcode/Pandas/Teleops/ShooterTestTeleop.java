package org.firstinspires.ftc.teamcode.Pandas.Teleops;

import com.bylazar.configurables.GlobalConfigurables;
import com.bylazar.configurables.Plugin;
import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.configurables.variables.generics.GenericField;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import com.seattlesolvers.solverslib.command.CommandOpMode;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.hardware.motors.MotorEx;
import com.seattlesolvers.solverslib.hardware.servos.ServoEx;

import org.firstinspires.ftc.teamcode.Pandas.Commands.ShooterCommands.RevToVelocityCommand;
import org.firstinspires.ftc.teamcode.Pandas.Commands.ShooterCommands.ShooterDefaultCommand;
import org.firstinspires.ftc.teamcode.Pandas.RobotConstants;
import org.firstinspires.ftc.teamcode.Pandas.Oi;
import org.firstinspires.ftc.teamcode.Pandas.Subsystems.ShooterSubsystem;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

@Configurable
@TeleOp(group = "tests", name = "pandasShooterTest")
public class ShooterTestTeleop extends CommandOpMode {

    MotorEx flywheel;
    ServoEx hoodSwaper;

    Oi oi;
    ShooterSubsystem shooterSub;

    TelemetryManager panelsTelemetry;

    public static volatile double panelsProbe = 15;

    int count = 0;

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

//      Hardware
        flywheel = new MotorEx(hardwareMap, RobotConstants.Hardware.FLYWHEEL, RobotConstants.Shooter.FLYWHEEL_TICKS_PER_REVOLUTION, RobotConstants.Shooter.MAX_HOOD_ANGLE);

        hoodSwaper = new ServoEx(hardwareMap, RobotConstants.Hardware.HOOD_SWAPER, RobotConstants.Shooter.MIN_HOOD_ANGLE, RobotConstants.Shooter.MAX_HOOD_ANGLE);

        // Subsystems
        oi = new Oi(
                new GamepadEx(gamepad1),
                new GamepadEx(gamepad2));

        shooterSub = new ShooterSubsystem(hardwareMap);
        register(shooterSub);
        shooterSub.setDefaultCommand(new ShooterDefaultCommand(shooterSub, RobotConstants.Shooter.HOOD_REST_POSITION));
    }

    @Override
    public void run() {
        super.run();

        oi.revShooter().whileActiveContinuous(new RevToVelocityCommand(shooterSub, RobotConstants.Control.TEST_TARGET));
        panelsTelemetry.addData("Actual RPM", shooterSub.getVelocity());
        panelsTelemetry.addData("Test target RPM", RobotConstants.Control.TEST_TARGET);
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