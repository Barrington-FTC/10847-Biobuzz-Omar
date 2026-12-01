package org.firstinspires.ftc.teamcode.Experimentation;

import com.pedropathing.math.Pose;

public enum HiveCords {
    RED_AUDIENCE(57.843359,51.308),
    RED_AWAY(57.843359, 89.875),
    BLUE_AUDIENCE(83.3435,51.308),
    BLUE_AWAY(83.3435, 89.875);

    public final double x;
    public final double y;
    HiveCords(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public HiveCords opposite(boolean switchHive) {
        if (!switchHive) {
            return this;
        }
        switch (this) {
            case RED_AUDIENCE:  return RED_AWAY;
            case RED_AWAY:      return RED_AUDIENCE;
            case BLUE_AUDIENCE: return BLUE_AWAY;
            case BLUE_AWAY:     return BLUE_AUDIENCE;
            default:            return this;
        }
    }

    public double xDistanceTo(Pose pose) {
        return this.x - pose.x();
    }

    public double yDistanceTo(Pose pose) {
        return this.y - pose.y();
    }

    public double distanceTo(Pose pose) {
        return Math.hypot(xDistanceTo(pose), yDistanceTo(pose));
    }
}
