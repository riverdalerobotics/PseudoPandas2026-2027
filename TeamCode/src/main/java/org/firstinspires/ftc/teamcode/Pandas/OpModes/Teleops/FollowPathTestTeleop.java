package org.firstinspires.ftc.teamcode.Pandas.OpModes.Teleops;

import com.bylazar.gamepad.Gamepad;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.seattlesolvers.solverslib.command.CommandOpMode;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

import static com.pedropathing.api.Paths.*;

import com.pedropathing.paths.Path;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.command.button.GamepadButton;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import com.seattlesolvers.solverslib.pedroCommand.FollowPathCommand;

@TeleOp(group = "pedroTests", name = "cycle 3 pos")
public class FollowPathTestTeleop extends CommandOpMode {
    Follower follower;
    GamepadEx driver, operator;
    Button doPath1, doPath2, doPath3;

    PoseFactory p = PoseFactory.degrees();
    Pose startPos = p.of(0,0,0);
    Pose secondPos = p.of(0, 0, 120);
    Pose thirdPos = p.of(0, 0, 240);

    private Path path1() {
        return line(startPos, secondPos).linear(startPos, secondPos);
    }

    private Path path2() {
        return line(secondPos, thirdPos).linear(secondPos, thirdPos);
    }

    private Path path3() {
        return line(thirdPos, startPos).linear(thirdPos, startPos);
    }

    @Override
    public void initialize() {
        follower = Constants.createFollower(hardwareMap);
        follower.setPose(startPos);

        driver = new GamepadEx(gamepad1);
        operator = new GamepadEx(gamepad2);

        doPath1 = new GamepadButton(driver, GamepadKeys.Button.DPAD_UP);
        doPath2 = new GamepadButton(driver, GamepadKeys.Button.DPAD_RIGHT);
        doPath3 = new GamepadButton(driver, GamepadKeys.Button.DPAD_LEFT);
    }

    @Override
    public void run() {
        super.run();
        doPath1.whenPressed(new FollowPathCommand(follower, path1()));
        doPath2.whenPressed(new FollowPathCommand(follower, path2()));
        doPath3.whenPressed(new FollowPathCommand(follower, path3()));
    }
}
