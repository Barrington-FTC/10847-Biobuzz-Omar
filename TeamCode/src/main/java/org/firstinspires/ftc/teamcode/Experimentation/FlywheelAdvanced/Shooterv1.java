package org.firstinspires.ftc.teamcode.Experimentation.FlywheelAdvanced;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.util.Range;

public class Shooterv1 {
    public static final double h = 53.5; // Double Check This
    public static final double targetAngle = -30.0;
    public static final double g = 386.09; // Could be a negative gemini says positive tho
    public static final double MAX_ANGLE = 90 - 5;
    public static final double MIN_ANGLE = 90 - 45;

    public static double calculateHoodAngle(double x) {
        double a = Math.toDegrees(Math.atan((2 * h)/x - Math.tan(Math.toRadians(targetAngle))));
        return a;
    }
    public static double calculateVelocity(double x, double a) {
        double v = Math.sqrt( (g * Math.pow(x, 2)) / (2 * Math.pow(Math.cos(Math.toRadians(a)), 2) * (x * Math.tan(Math.toRadians(a)) - h)));
        return v;
    }

    public static double calculateRelevantTheta(Follower follower, double x, double y) {
        double velocityAngle = Math.toDegrees(follower.velocity().toVector2D().theta());
        double lineAngle = Math.toDegrees(Math.atan2(y, x));
        double relevantAngle = velocityAngle - lineAngle;
        return relevantAngle;
    }

    public static double calculateRadialComponent(Follower follower, double relevantAngle) {
        double velocityMagnitude = Math.sqrt(Math.pow(follower.velocity().vx, 2) + Math.pow(follower.velocity().vy, 2));
        double radialComponent = -Math.cos(Math.toRadians(relevantAngle)) * velocityMagnitude;
        return  radialComponent;
    }
    public static double calculateTangentialComponent(Follower follower, double relevantAngle) {
        double velocityMagnitude = Math.sqrt(Math.pow(follower.velocity().vx, 2) + Math.pow(follower.velocity().vy, 2));
        double tangentialComponent = Math.sin(Math.toRadians(relevantAngle)) * velocityMagnitude;
        return  tangentialComponent;
    }

    public static double calculateTime(double x, double a, double v) {
        double t = x / (v * Math.cos(Math.toRadians(a)));
        return  t;
    }

    public static double compensatedVX(double v, double a, double radialComponent) {
        double vXCompensated = v * Math.cos(Math.toRadians(a)) + radialComponent;
        return  vXCompensated;
    }

    public static double calculateVXHypotenuse(double vXCompensated, double tangetialComponent) {
        double vXHypotoneuse = Math.sqrt( Math.pow(vXCompensated, 2) + Math.pow(tangetialComponent, 2) );
        return  vXHypotoneuse;
    }

    public static double calculateVY(double v, double a) {
        double vY = v * Math.sin(Math.toRadians(a));
        return  vY;
    }

    public static double semiFinalA(double vY, double vX) {
        double a = Math.toDegrees(Math.atan2(vY, vX));
        return  a;
    }
    public static double clampAngle(double a) {
        return Range.clip(a, MIN_ANGLE, MAX_ANGLE);
    }

    public static double calculateTheX(double vX, double t) {
        double x = vX * t;
        return x;
    }
    public static double finalV(double x, double a) {
        double finalV = Math.sqrt((g * Math.pow(x, 2)) / (2 * Math.pow(Math.cos(Math.toRadians(a)), 2) * (x * Math.tan(Math.toRadians(a)) - h)));
        return finalV;
    }

    public static double turretOffset(double tangentialComponent, double vXCompensated) {
        double turretOffset = Math.toDegrees(Math.atan2(tangentialComponent, vXCompensated));
        return turretOffset;
    }

    public static double hoodAngle(double a) {
        double hoodAngle = 90 - a;
        return  hoodAngle;
    }
}
