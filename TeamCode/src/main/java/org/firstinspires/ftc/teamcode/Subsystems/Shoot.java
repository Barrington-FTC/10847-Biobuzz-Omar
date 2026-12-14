package org.firstinspires.ftc.teamcode.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Mechanisims.Barricade;
import org.firstinspires.ftc.teamcode.Mechanisims.Flywheelv2;
import org.firstinspires.ftc.teamcode.Mechanisims.Transfer;

public class Shoot {
    Barricade barricade = new Barricade();
    Transfer transfer = new Transfer();
    Flywheelv2 flywheelv2 = new Flywheelv2();

    public void init(HardwareMap hwMap) {
        barricade.init(hwMap);
        transfer.init(hwMap);
        flywheelv2.init(hwMap);
    }

    public void shoot(boolean shoot, double targetRPM) {
        boolean ready = flywheelv2.flywheelReady(targetRPM);
        if (shoot && ready) {
            barricade.down();
            transfer.transfer(true);
        }
        else {
            barricade.up();
            transfer.transfer(false);
        }

    }

}
