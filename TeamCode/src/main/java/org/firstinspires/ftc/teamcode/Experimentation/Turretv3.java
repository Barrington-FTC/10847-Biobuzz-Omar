package org.firstinspires.ftc.teamcode.Experimentation;

import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class Turretv3 {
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


    public void init(HardwareMap hwMap) {
        // Initialization code for the turret hardware
        turret = hwMap.get(DcMotorEx.class, "turret");
        absoluteEncoder = hwMap.get(AnalogInput.class, "absolute_encoder");

        turret.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        turret.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        turret.setTargetPosition(0);
        turret.setMode(DcMotorEx.RunMode.RUN_TO_POSITION);
        turret.setPower(1.0);

        startAngle = (absoluteEncoder.getVoltage() - OFFSET) / voltsPerDegree;
        if (startAngle > 90) {
            startAngle -= 180;
        }
    }

    public void rotate(double xDistance, double yDistance, double heading) {
        double targetAngle = calculateAngle(xDistance, yDistance, heading);

        int targetTicks = (int) Math.round(targetAngle * ticksPerDegree);
        turret.setTargetPosition(targetTicks);
    }

    private double calculateAngle(double xDistance, double yDistance, double heading) {
        double targetAngle = Math.atan2(yDistance, xDistance);
        targetAngle = Math.toDegrees(targetAngle);

        targetAngle -= heading;

        targetAngle = AngleUnit.normalizeDegrees(targetAngle);
        targetAngle = Range.clip(targetAngle, MIN_TURRET_ANGLE, MAX_TURRET_ANGLE);

        targetAngle -= startAngle;
        return targetAngle;
    }

}
