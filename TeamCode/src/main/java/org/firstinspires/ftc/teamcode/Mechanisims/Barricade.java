package org.firstinspires.ftc.teamcode.Mechanisims;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import dev.frozenmilk.dairy.cachinghardware.CachingServo;

public class Barricade {
    private final double BARRICADE_DOWN = 0.0;
    private final double BARRICADE_UP = 1.0;
    private Servo barricade;
    public void init(HardwareMap hwMap) {
        barricade = new CachingServo(hwMap.get(Servo.class, "barricade"));
    }

    public void down() {
        barricade.setPosition(BARRICADE_DOWN);
    }
    public void up() {
        barricade.setPosition(BARRICADE_UP);
    }
}
