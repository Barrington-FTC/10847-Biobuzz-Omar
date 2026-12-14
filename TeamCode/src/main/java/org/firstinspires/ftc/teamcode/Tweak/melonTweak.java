    package org.firstinspires.ftc.teamcode.Tweak;

    import com.qualcomm.robotcore.eventloop.opmode.OpMode;
    import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
    import com.qualcomm.robotcore.hardware.AnalogInput;
    @TeleOp
    public class melonTweak extends OpMode{
        private AnalogInput absoluteEncoder;
        @Override
        public void init() {
            absoluteEncoder = hardwareMap.get(AnalogInput.class, "absolute_encoder");
        }

        @Override
        public void loop() {
            telemetry.addData("Absolute Encoder Voltage:", absoluteEncoder.getVoltage());
        }
    }