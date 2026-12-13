package org.firstinspires.ftc.teamcode.Mechanisims;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import dev.frozenmilk.dairy.cachinghardware.CachingDcMotorEx;

public class Transfer {
    private DcMotorEx transfer;
    public void init(HardwareMap hwMap) {
        transfer = new CachingDcMotorEx(hwMap.get(DcMotorEx.class, "transfer"), 0.01);

        transfer.setDirection(DcMotorEx.Direction.FORWARD);
        transfer.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

        transfer.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
    }

    public void transfer(boolean shoot) {
        if (shoot) {
            transfer.setPower(1.0);
        }
        else {
            transfer.setPower(0.0);
        }
    }
}
