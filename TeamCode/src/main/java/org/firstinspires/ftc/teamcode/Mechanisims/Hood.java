package org.firstinspires.ftc.teamcode.Mechanisims;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import dev.frozenmilk.dairy.cachinghardware.CachingServo;

public class Hood {
    private Servo hood;
    public void init(HardwareMap hwMap) {
        hood = new CachingServo(hwMap.get(Servo.class, "hood"), 0.005);
    }
    public void adjust(double hoodPosition) {
        hood.setPosition(hoodPosition);
    }
}
