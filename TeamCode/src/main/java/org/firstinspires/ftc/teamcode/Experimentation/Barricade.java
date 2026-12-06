package org.firstinspires.ftc.teamcode.Experimentation;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Barricade {
    private final double BARRICADE_DOWN = 0.5;
    private final double BARRICADE_UP = 0.7;
    private Servo barricade;
    public void init(HardwareMap hwMap) {
        barricade = hwMap.get(Servo.class, "barricade");
    }

    public void down() {
        barricade.setPosition(BARRICADE_DOWN);
    }
    public void up() {
        barricade.setPosition(BARRICADE_UP);
    }
}
