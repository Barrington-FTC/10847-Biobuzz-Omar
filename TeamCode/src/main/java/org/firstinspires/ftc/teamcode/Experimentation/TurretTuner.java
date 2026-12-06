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
    }
    @Override
    public void loop() {
        double currentPos = turret.getCurrentPosition();
        double currentAngle = (currentPos / ticksPerDegree) + startAngle;
        double error = targetAngle - currentAngle;

        double ticksPerSec = turret.getVelocity();
        double degsPerSec = ticksPerSec / ticksPerDegree;

        double P = kP * error;
        double D = -kD * degsPerSec;

        double S = Math.signum(error) * kS;
        if (Math.abs(error) < 1.0) {
            S = 0.0;
        }
        double power = P + D + S;
        power = Range.clip(power, -1.0, 1.0);
        turret.setPower(power);

    }



}
