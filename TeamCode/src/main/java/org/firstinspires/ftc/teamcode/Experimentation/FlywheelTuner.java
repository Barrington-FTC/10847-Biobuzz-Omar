package org.firstinspires.ftc.teamcode.Experimentation;
import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import com.bylazar.*;
@Configurable
@TeleOp
public class FlywheelTuner extends OpMode {
    Flywheelv2 flywheel = new Flywheelv2();
    Transfer transfer = new Transfer();
    public static double targetRPM = 2200;

    @Override
    public void init() {
        flywheel.init(hardwareMap);
        transfer.init(hardwareMap);
        //panelsTelemetry = Panels.getTelemetry();
    }

    @Override
    public void loop() {
        flywheel.setRPM(targetRPM);
        transfer.transfer(gamepad1.right_bumper);

//        panelsTelemetry.debug("Target RPM", targetRPM);
//        panelsTelemetry.debug("Current RPM", flywheel.getRPM());
//        panelsTelemetry.debug("RPM Error", targetRPM - flywheel.getRPM());
//        panelsTelemetry.update(telemetry);
    }
}
