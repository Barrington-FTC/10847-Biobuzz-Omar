//package org.firstinspires.ftc.teamcode.Experimentation.FlywheelAdvanced;
//
//import com.bylazar.ftcontrol.panels.Panels;
//import com.bylazar.ftcontrol.panels.integration.TelemetryManager; // Updated Telemetry import
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//
//
//@TeleOp(name = "kSTuner")
//public class kSTuner extends OpMode {
//    private TelemetryManager panelsTelemetry;
//
//    Flywheel flywheel = new Flywheel();
//
//    public static double kS = 0.065;
//
//    @Override
//    public void init() {
//        flywheel.init(hardwareMap);
//        panelsTelemetry = Panels.getTelemetry();
//    }
//
//    @Override
//    public void loop() {
//
//
//        flywheel.setFlywheelPower(kS);
//        telemetry.addData("kS", "%.6f", kS);
//        telemetry.addData("RPM", flywheel.getRPM());
//        telemetry.addData("Ticks Per Second", flywheel.getTicksPerSec());
//
//        telemetry.update();
//    }
//}
