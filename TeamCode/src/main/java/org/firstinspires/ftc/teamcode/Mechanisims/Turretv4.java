package org.firstinspires.ftc.teamcode.Mechanisims;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.AnalogInput;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

import dev.frozenmilk.dairy.cachinghardware.CachingDcMotorEx;

@Configurable
public class Turretv4 {
    private DcMotorEx turret;
    private AnalogInput absoluteEncoder;
    private VoltageSensor voltageSensor;

    private static final double gearRatio = 2;
    private static final double voltsPerDegree = (3.2 / 360.0) * gearRatio;
    private double startAngle = 0;
    private static final double ticksPerRev = 4096.0;
    private static final double ticksPerDegree = (ticksPerRev / 360.0) * gearRatio;
    private static final double MIN_TURRET_ANGLE= -180.0;
    private static final double MAX_TURRET_ANGLE = 180.0;
    private static final double OFFSET = 3.225;
    ///TUNED IN TURRET TUNER
    //private static final double kP = 0.07, kS = 0.085, kD = 0.003;
    ///Working Numbers
    //private static final double kP = 0.035, kS = 0.085, kD = 0.00;
    public static double kP = 0.04, kS = 0.07, kD = 0.00;
    private static final double TUNED_VOLTAGE = 13.07;
    private double currentVoltage = TUNED_VOLTAGE;
    private long lastVoltageTime = 0;
    private double lastError = 0;
    private long lastTime = 0;
    public double deltaTime;
    private static final double D_FILTER_ALPHA = 0.45; // 0.0 = heavy smoothing, 1.0 = no filtering
    private double lastFilteredDerivative = 0;
    public void init(HardwareMap hwMap) {
        // Initialization code for the turret hardware
        turret = new CachingDcMotorEx(hwMap.get(DcMotorEx.class, "turret"), 0.01);
        absoluteEncoder = hwMap.get(AnalogInput.class, "absolute_encoder");

        turret.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        turret.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        turret.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        voltageSensor = hwMap.voltageSensor.iterator().next();

        startAngle = (absoluteEncoder.getVoltage() - OFFSET) / voltsPerDegree;
        if (startAngle > 90) {
            startAngle -= 180;
        }
    }

    public void start() {
        lastTime = System.nanoTime();
        lastFilteredDerivative = 0;
    }

    public void rotate(double xDistance, double yDistance, double heading, double turretOffset) {
        double currentPos = turret.getCurrentPosition();
        double currentAngle = ( currentPos / ticksPerDegree) + startAngle;
        double targetAngle = calculateAngle(xDistance, yDistance, heading, turretOffset);
        double error = targetAngle - currentAngle;
        double deltaError = error - lastError;

        long time = System.nanoTime();
        deltaTime = (time - lastTime) / 1e9;
        double rawDerivative = 0;
        if (deltaTime > 0) {
            rawDerivative = deltaError / deltaTime;
        }
        // Blend 65% new velocity with 35% previous smoothed velocity
        double filteredDerivative = (D_FILTER_ALPHA * rawDerivative) + ((1.0 - D_FILTER_ALPHA) * lastFilteredDerivative);
        lastFilteredDerivative = filteredDerivative;

        double P = kP * error;
        double D = kD * filteredDerivative;

        double S = Math.signum(error) * kS;

        double power = P + D + S;
        if (time - lastVoltageTime > 1000000000L) {
            currentVoltage = voltageSensor.getVoltage();
            lastVoltageTime = time;
        }
        power *= (TUNED_VOLTAGE / currentVoltage) ;
        if (Math.abs(error) < 1) {
            power = 0;
        }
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
