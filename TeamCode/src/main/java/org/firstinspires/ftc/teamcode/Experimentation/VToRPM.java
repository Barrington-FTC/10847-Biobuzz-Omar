package org.firstinspires.ftc.teamcode.Experimentation;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;


@TeleOp
public class VToRPM extends OpMode {
    static DcMotorEx flywheel;
    Transfer transfer = new Transfer();
    public static double rpm = 1420;
    //TelemetryManager panelsTelemetry;

    @Override
    public void init() {
        flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
        flywheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        flywheel.setDirection(DcMotorSimple.Direction.REVERSE);
        transfer.init(hardwareMap);
        //panelsTelemetry = Panels.getTelemetry();;

    }

    @Override
    public void loop() {
        transfer.transfer(true);
        setRPM(rpm);
        //panelsTelemetry.debug("ticks"+ flywheel.getVelocity());
        //panelsTelemetry.debug("RPM"+ getRPM());

        //panelsTelemetry.update(telemetry);
    }

    public void setRPM(double rpm) {
        flywheel.setVelocity((int) (Math.round(((rpm/60.0 * 28.0) / 0.9))));
    }

    public static double getRPM() {
        return (((flywheel.getVelocity() * 60) / 28) * 0.9);
    }
}