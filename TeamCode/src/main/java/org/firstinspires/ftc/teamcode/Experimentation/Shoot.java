package org.firstinspires.ftc.teamcode.Experimentation;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Experimentation.FlywheelAdvanced.Shooterv2;

public class Shoot {
    Barricade barricade = new Barricade();
    Transfer transfer = new Transfer();

    public void init(HardwareMap hwMap) {
        barricade.init(hwMap);
        transfer.init(hwMap);
    }

    public void shoot(boolean shoot) {
        if (shoot) {
            barricade.down();
        }
        else {
            barricade.up();
        }
        transfer.transfer(shoot);
    }

}
