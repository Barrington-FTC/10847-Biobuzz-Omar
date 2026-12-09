package org.firstinspires.ftc.teamcode.Tweak;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;
@Configurable
@TeleOp
public class hoodTweak extends OpMode {
    private Servo hood;
    public static double hoodPos = 0.85;

    @Override
    public void init() {
        hood = hardwareMap.get(Servo.class, "hood");
        hood.setDirection(Servo.Direction.FORWARD);
        hood.setPosition(0);
    }

    @Override
    public void loop() {
        hood.setPosition(hoodPos);
        telemetry.addData("Hood Position: ", hood.getPosition());
        telemetry.update();

    }
}