package org.firstinspires.ftc.teamcode.Experimentation;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Transfer {
    private DcMotorEx transfer;
    public void init(HardwareMap hwMap) {
        transfer = hwMap.get(DcMotorEx.class, "transfer");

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
