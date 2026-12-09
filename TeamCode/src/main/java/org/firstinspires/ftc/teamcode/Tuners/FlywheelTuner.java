package org.firstinspires.ftc.teamcode.Tuners;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Mechanisims.Flywheelv2;
import org.firstinspires.ftc.teamcode.Mechanisims.Hood;
import org.firstinspires.ftc.teamcode.Mechanisims.Transfer;

@Configurable
@TeleOp
public class FlywheelTuner extends OpMode {
    Flywheelv2 flywheel = new Flywheelv2();
    public static double targetRPM = 2200;
    private TelemetryManager panelsTelemetry;
    @Override
    public void init() {
        flywheel.init(hardwareMap);
        panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();
    }

    @Override
    public void loop() {
        flywheel.setRPM(targetRPM);
        panelsTelemetry.debug("CURRENT RPM:" + flywheel.getRPM());
        panelsTelemetry.debug("TARGET RPM:" + targetRPM);
        panelsTelemetry.update(telemetry);
    }
}
