package org.firstinspires.ftc.teamcode.Pandas;

import com.seattlesolvers.solverslib.command.button.GamepadButton;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;

public class Oi {
    GamepadEx driver, operator;

    public Oi (GamepadEx driver, GamepadEx operator) {
        this.driver = driver;
        this.operator = operator;
    }

    //driver
    public double[] driveValues() {
        return new double[] {operator.getLeftY(), operator.getLeftX(), operator.getRightX(), operator.getRightY()};
    }

    public GamepadButton revShooter() {
        return new GamepadButton(operator, GamepadKeys.Button.X);
    }

    public GamepadButton openShooter() {
        return new GamepadButton(operator, GamepadKeys.Button.RIGHT_BUMPER);
    }
}
