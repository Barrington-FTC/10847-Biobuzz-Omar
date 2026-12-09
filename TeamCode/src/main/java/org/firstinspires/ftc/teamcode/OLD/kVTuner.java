package org.firstinspires.ftc.teamcode.OLD;


import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;


@TeleOp(name = "kVTuner")
public class kVTuner extends OpMode {

    Flywheel flywheel = new Flywheel();

    public static double kV;
    public double kS = 0.065;

    public double goalRPM = 1500;

    @Override
    public void init() {
        flywheel.init(hardwareMap);

    }

    @Override
    public void loop() {

        double power = (kV * goalRPM) + kS;

        flywheel.setFlywheelPower(power);
        telemetry.addData("kV", "%.6f", kV);
        telemetry.addData("RPM", flywheel.getRPM());
        telemetry.addData("Ticks Per Second", flywheel.getTicksPerSec());

        telemetry.update();
    }
}
