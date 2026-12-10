package org.firstinspires.ftc.teamcode.Pandas.Commands.ChassisCommands;

import com.pedropathing.math.Pose;
import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.Pandas.Subsystems.ChassisSubsystemOTOS;

public class ChassisResetOtosCommand extends CommandBase {
    ChassisSubsystemOTOS chassis;
    public ChassisResetOtosCommand(ChassisSubsystemOTOS chassis) {
        this.chassis = chassis;
        addRequirements(chassis);
    }

    @Override
    public void initialize() {
        super.initialize();
        chassis.resetPosition();
    }

    @Override
    public boolean isFinished() {
        return super.isFinished();
    }
}
