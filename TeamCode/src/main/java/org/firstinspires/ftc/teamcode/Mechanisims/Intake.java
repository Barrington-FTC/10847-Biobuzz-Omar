package org.firstinspires.ftc.teamcode.Mechanisims;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import dev.frozenmilk.dairy.cachinghardware.CachingDcMotorEx;

public class Intake {
    private DcMotorEx intakeMotor;
    public static final double DEAD_ZONE = 0.4;

    public void init (HardwareMap hwMap) {
        intakeMotor = new CachingDcMotorEx(hwMap.get(DcMotorEx.class, "intake"), 0.01);

        intakeMotor.setDirection(DcMotorEx.Direction.REVERSE);
        intakeMotor.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

        intakeMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
    }
    public void intake (double intakeSpeed) {
        double targetPower = 0.0;

        if (intakeSpeed >= DEAD_ZONE) {
            targetPower= 1.0;
        }
        else if (intakeSpeed <= -DEAD_ZONE) {
            targetPower = -1.0;
        }
        else {
            targetPower = -0.1;
        }
        intakeMotor.setPower(targetPower);
    }
}
