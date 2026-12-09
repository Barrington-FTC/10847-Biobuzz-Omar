package org.firstinspires.ftc.teamcode.Tweak;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@Configurable
@TeleOp
public class BarricadeTweak extends OpMode {
    private Servo barricade;
    public static double barricadePos = 0.85;

    @Override
    public void init() {
        barricade = hardwareMap.get(Servo.class, "barricade");
        barricade.setDirection(Servo.Direction.FORWARD);
        barricade.setPosition(0);
    }

    @Override
    public void loop() {
        barricade.setPosition(barricadePos);
        telemetry.addData("Hood Position: ", barricade.getPosition());
        telemetry.update();

    }
}