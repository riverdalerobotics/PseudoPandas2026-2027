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

    public GamepadEx getDriver() {
        return driver;
    }

    public GamepadEx getOperator() {
        return operator;
    }

    //driver
    public double[] driveValues() {
        return new double[] {driver.getLeftY(), driver.getLeftX(), driver.getRightX(), driver.getRightY()};
    }

    public GamepadButton revShooter() {
        return new GamepadButton(operator, GamepadKeys.Button.X);
    }

    public GamepadButton openShooter() {
        return new GamepadButton(operator, GamepadKeys.Button.RIGHT_BUMPER);
    }

    //operator
    public GamepadButton intakeIn() {
        return new GamepadButton(operator, GamepadKeys.Button.A);
    }

    public GamepadButton intakeOut() {
        return new GamepadButton(operator, GamepadKeys.Button.B);
    }
}