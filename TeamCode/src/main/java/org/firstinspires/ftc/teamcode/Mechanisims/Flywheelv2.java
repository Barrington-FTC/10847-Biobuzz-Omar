package org.firstinspires.ftc.teamcode.Mechanisims;


import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.Range;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import dev.frozenmilk.dairy.cachinghardware.CachingDcMotorEx;
import dev.frozenmilk.dairy.cachinghardware.CachingServo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
@Configurable
public class Flywheelv2 {
    private DcMotorEx flywheel;
    private VoltageSensor voltageSensor;
    private final double ticksPerEncoderRev = 28;
    private final double toothRatio = 36.0 / 40.0;
    private final double ticksPerFlywheelRev = ticksPerEncoderRev / toothRatio;
    public static double bangBangError = 10;
    private static final double TUNED_VOLTAGE = 13.4;
    public static double kS = 0.066, kV = 0.000203, kP = 0.05;

    public void init(HardwareMap hwMap) {
        flywheel = new CachingDcMotorEx(hwMap.get(DcMotorEx.class, "flywheel"), 0.01);
        flywheel.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        flywheel.setDirection(DcMotorEx.Direction.REVERSE);
        flywheel.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
        voltageSensor = hwMap.voltageSensor.iterator().next();
    }

    public void setRPM(double targetRPM) {
        if (targetRPM == 0) {
            flywheel.setPower(0);
            return;
        }
            double currentRPM = getRPM();
            double error = targetRPM - currentRPM;

            double power;
            /// Bang Bang
            if (error > bangBangError) {
                power = 1.0;
            }
            else {
                /// PSV
                double feedForward = (kV * targetRPM) + kS;
                double feedBack = kP * error;


                power = feedForward + feedBack;

                double batteryVoltage = voltageSensor.getVoltage();
                double voltageScale = TUNED_VOLTAGE / batteryVoltage;
                power *= voltageScale;

                power = Range.clip(power, 0.0, 1.0);
            }


            flywheel.setPower(power);
        }

    public double getRPM() {
        double ticksPerSec = flywheel.getVelocity();
        return Math.abs((ticksPerSec * 60) / ticksPerFlywheelRev);
    }

    public boolean flywheelReady(double targetRPM) {
        double currentRPM = getRPM();
        if (Math.abs(targetRPM - currentRPM) < 30) {
            return true;
        }
        return false;
    }

}
