package org.firstinspires.ftc.teamcode.Experimentation;

import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class Turretv4 {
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
    private static final double kP = 0, kS = 0.085, kD = 0;
    private long lastError = 0, lastTime = 0;

    public void init(HardwareMap hwMap) {
        // Initialization code for the turret hardware
        turret = hwMap.get(DcMotorEx.class, "turret");
        absoluteEncoder = hwMap.get(AnalogInput.class, "absolute_encoder");

        turret.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        turret.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        turret.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);


        startAngle = (absoluteEncoder.getVoltage() - OFFSET) / voltsPerDegree;
        if (startAngle > 90) {
            startAngle -= 180;
        }
    }

    public void rotate(double xDistance, double yDistance, double heading, double turretOffset) {
        double currentPos = turret.getCurrentPosition();
        double currentAngle = ( currentPos / ticksPerDegree) + startAngle;
        double targetAngle = calculateAngle(xDistance, yDistance, heading, turretOffset);
        long error = targetAngle - currentAngle;
        long deltaError = error - lastError;

        long time = System.nanoTime();
        long deltaTime = time - lastTime;
        long derivative = deltaError / deltaTime;

        double P = kP * error;
        double D = kD * derivative;

        double S = Math.signum(error) * kS;
        if (Math.abs(error) < 1.0) {
            S = 0.0;
        }
        double power = P + D + S;
        power = Range.clip(power, -1.0, 1.0);
        turret.setPower(power);

        lastError = error;
        lastTime = time;
    }

    private double calculateAngle(double xDistance, double yDistance, double heading, double turretOffset) {
        double targetAngle = Math.atan2(yDistance, xDistance);
        targetAngle = Math.toDegrees(targetAngle);

        targetAngle -= heading;
        targetAngle -= turretOffset;

        targetAngle = AngleUnit.normalizeDegrees(targetAngle);
        targetAngle = Range.clip(targetAngle, MIN_TURRET_ANGLE, MAX_TURRET_ANGLE);

        return targetAngle;
    }

}
