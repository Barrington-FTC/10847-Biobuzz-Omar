/*
package org.firstinspires.ftc.teamcode.Experimentation;

import com.qualcomm.robotcore.util.Range;

public class CustomPositionalPID {
    private double kS , kP;
    public CustomPositionalPID(double kS, double kP) {
        this.kS = kS;
        this.kP = kP;
    }
    public double customPositionalPower(double currentPosition, double targetPosition) {
        double power;
        double error = targetPosition - currentPosition;
        boolean positive = error > 0;

        kS = Math.signum(error) * Math.abs(kS);

        power = (error * kP) + kS;
        power = Range.clip(power , -1.0 , 1.0);
        return power;

    }
}
*/