package org.firstinspires.ftc.teamcode.Experimentation;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Hood {
    private Servo hood;
    public void init(HardwareMap hwMap) {
        hood = hwMap.get(Servo.class, "hood");
    }
    public void adjust(double hoodPosition) {
        hood.setPosition(hoodPosition);
    }
}
