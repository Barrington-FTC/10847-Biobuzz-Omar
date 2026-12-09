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
    Transfer transfer = new Transfer();
    public static double targetRPM = 2200;
    public static final double MIN_HOOD_ANGLE = 15;
    public static final double MAX_HOOD_ANGLE = 46.78;
    public static final double MIN_SERVO_POS =  0.89;
    public static final double MAX_SERVO_POS = 0.0;
    public static double hoodAngle = 15;
    private TelemetryManager panelsTelemetry;
    Hood hood = new Hood();
    @Override
    public void init() {
        flywheel.init(hardwareMap);
        transfer.init(hardwareMap);
        hood.init(hardwareMap);
        panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();
    }

    @Override
    public void loop() {
        flywheel.setRPM(targetRPM, telemetry);
        transfer.transfer(true);
        double servoPos = (hoodAngle - MIN_HOOD_ANGLE) * ((MAX_SERVO_POS - MIN_SERVO_POS) / (MAX_HOOD_ANGLE - MIN_HOOD_ANGLE)) + MIN_SERVO_POS;
        hood.adjust(servoPos);
        panelsTelemetry.debug("CURRENT RPM:" + flywheel.getRPM());
        panelsTelemetry.debug("TARGET RPM:" + targetRPM);
        panelsTelemetry.debug("Hood Angle" + hoodAngle);
        panelsTelemetry.update(telemetry);
    }
}
