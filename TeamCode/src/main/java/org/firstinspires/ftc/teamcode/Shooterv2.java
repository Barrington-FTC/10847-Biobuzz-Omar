    package org.firstinspires.ftc.teamcode;

import com.bylazar.configurables.annotations.Configurable;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.util.Range;
@Configurable
    public class Shooterv2 {
    public static final double h = 59.504 - 9.6; // Double Check This
    public static final double targetAngle = -30.0;
    public static final double g = 386.09; // Could be a negative gemini says positive tho
    public static final double MIN_HOOD_ANGLE = 15;
    public static final double MAX_HOOD_ANGLE = 46.78;
    public static final double MIN_ANGLE = 90 - MAX_HOOD_ANGLE;
    public static final double MAX_ANGLE =  90 - MIN_HOOD_ANGLE;
    public static final double MIN_SERVO_POS =  0.89;
    public static final double MAX_SERVO_POS = 0.0;
    public static double k = 1.1,  b = 0.0;

    public static class ShooterAnswers {
        public double rpm;
        public double servoPos;
        public double turretOffset;

        public ShooterAnswers(double rpm, double servoPos, double turretOffset) {
            this.rpm = rpm;
            this.servoPos = servoPos;
            this.turretOffset = turretOffset;
        }
    }
    public static ShooterAnswers calculateShot(Follower follower, HiveCords targetHive) {
        Pose pose = follower.pose();
        double x = targetHive.xDistanceTo(pose);
        double y = targetHive.yDistanceTo(pose);
        double d = targetHive.distanceTo(pose);

        // Calculate Relevant Theta
        double velocityAngle = Math.toDegrees(follower.velocity().toVector2D().theta());
        double lineAngle = Math.toDegrees(Math.atan2(y, x));
        double relevantAngle = velocityAngle - lineAngle;

        //Get Radial & Tangential Components
        double radialComponent = -Math.cos(Math.toRadians(relevantAngle)) * follower.velocity().toVector().magnitude();
        double tangentialComponent = Math.sin(Math.toRadians(relevantAngle)) * follower.velocity().toVector().magnitude();

        double a = Math.toDegrees(Math.atan(2 * h/ (d) - Math.tan(Math.toRadians(targetAngle))) );

        double v = Math.sqrt( (g * Math.pow(d, 2)) / (2 * Math.pow(Math.cos(Math.toRadians(a)), 2) * (d * Math.tan(Math.toRadians(a)) - h)));

        double t = d / (v * Math.cos((Math.toRadians(a))));

        double vXComp = v * Math.cos(Math.toRadians(a)) + radialComponent;

        double vXHyp = Math.sqrt( Math.pow(vXComp, 2) + Math.pow(tangentialComponent, 2) );

        double dNew = vXHyp * t;

        double vY = v * Math.sin(Math.toRadians(a));

        a = Math.toDegrees(Math.atan2(vY, vXHyp));

        a = Range.clip(a, MIN_ANGLE, MAX_ANGLE);

        v = Math.sqrt((g * Math.pow(dNew, 2)) / (2 * Math.pow(Math.cos(Math.toRadians(a)), 2) * (dNew * Math.tan(Math.toRadians(a)) - h)));

        //double rpm = (8.75444 * v) + 187.16514;
        //double rpm = (9.36 * v) + 15.2;
        double rpm = (60 * v) / ((72.0 / 25.4) * Math.PI);
        rpm *= k;
        rpm += b;
        double turretOffset = Math.toDegrees(Math.atan2(tangentialComponent, vXComp));

        double hoodAngle = 90 - a;

        double servoPos = (hoodAngle - MIN_HOOD_ANGLE) * ((MAX_SERVO_POS - MIN_SERVO_POS) / (MAX_HOOD_ANGLE - MIN_HOOD_ANGLE)) + MIN_SERVO_POS;

        ShooterAnswers shooterAnswers = new ShooterAnswers(rpm, servoPos, turretOffset);

        return shooterAnswers;
    }


}
