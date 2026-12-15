package org.firstinspires.ftc.teamcode.Pandas.OpModes.Teleops;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Pandas.RobotConstants;

@TeleOp(name = "Blue Main Telep", group = "scoring opModes")
public class PandasTeleopRed extends PandasTeleopBlue{
    @Override
    public void setTeam() {
        super.teamColourIndex = RobotConstants.getRedIndex();
    }
}
