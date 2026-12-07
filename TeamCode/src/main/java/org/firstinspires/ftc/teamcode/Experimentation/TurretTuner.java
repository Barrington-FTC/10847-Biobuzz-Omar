package org.firstinspires.ftc.teamcode.Experimentation;

import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.panels.Panels;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
@Configurable
@TeleOp
public class TurretTuner extends OpMode {
    private DcMotorEx turret;
    private AnalogInput absoluteEncoder;

    private static final double gearRatio = 2;
    private static final double voltsPerDegree = (3.2 / 360.0) * gearRatio;
    private double startAngle = 0;
    private static final double ticksPerRev = 4096.0;
    private static final double ticksPerDegree = (ticksPerRev / 360.0) * gearRatio;
    private static final double MIN_TURRET_ANGLE= -180.0;
    private static final double MAX_TURRET_ANGLE = 180.0;
    private static final double OFFSET = 0.1065;
    public static double kP = 0, kS = 0.085, kD = 0;
    public static double targetAngle = 0;
    private long lastTime = 0;
    private double lastError = 0;
    private TelemetryManager panelsTelemetry;
    @Override
    public void init() {
        // Initialization code for the turret hardware
        turret = hardwareMap.get(DcMotorEx.class, "turret");
        absoluteEncoder = hardwareMap.get(AnalogInput.class, "absolute_encoder");

        turret.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        turret.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        turret.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        startAngle = (absoluteEncoder.getVoltage() - OFFSET) / voltsPerDegree;
        if (startAngle > 90) {
            startAngle -= 180;
        }
        panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();
    }

    @Override
    public void start() {
        lastTime = System.nanoTime();
    }

    @Override
    public void loop() {
        double currentPos = turret.getCurrentPosition();
        double currentAngle = ( currentPos / ticksPerDegree) + startAngle;
        double error = targetAngle - currentAngle;
        double deltaError = error - lastError;

        long time = System.nanoTime();
        double deltaTime = (time - lastTime) / 1e9;
        double derivative = 0;
        if (deltaTime > 0) {
            derivative = deltaError / deltaTime;
        }
        double P = kP * error;
        double D = kD * derivative;

        double S = Math.signum(error) * kS;

        double power = P + D + S;
        if (Math.abs(error) < .9) {
            power = 0;
        }
        power = Range.clip(power, -1.0, 1.0);
        turret.setPower(power);

        lastError = error;
        lastTime = time;
        panelsTelemetry.debug("Loop Time:" + deltaTime * 1000);

        panelsTelemetry.debug("1. Target Angle"+ targetAngle);
        panelsTelemetry.debug("2. Current Angle"+ currentAngle);
        panelsTelemetry.debug("3. Error"+ error);
        panelsTelemetry.debug("4. Power Output"+ power);
        panelsTelemetry.debug("5. P Power"+ P);
        panelsTelemetry.debug("6. D Power"+ D);

        panelsTelemetry.update(telemetry);
    }



}
