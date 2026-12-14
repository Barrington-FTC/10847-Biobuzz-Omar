package org.firstinspires.ftc.teamcode;

import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Mechanisims.Flywheelv2;
import org.firstinspires.ftc.teamcode.Mechanisims.Hood;
import org.firstinspires.ftc.teamcode.Subsystems.Shoot;
import org.firstinspires.ftc.teamcode.Mechanisims.Intake;
import org.firstinspires.ftc.teamcode.Mechanisims.MecanumDrive;
import org.firstinspires.ftc.teamcode.Mechanisims.Transfer;
import org.firstinspires.ftc.teamcode.Mechanisims.Turretv4;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.List;

@TeleOp
public class BlueTeleop extends OpMode {
    Intake intake = new Intake();
    Transfer transfer = new Transfer();
    MecanumDrive drive = new MecanumDrive();
    Turretv4 turret = new Turretv4();
    Shooterv2.ShooterAnswers shooterAnswers;
    Shoot shoot = new Shoot();
    Hood hood = new Hood();
    Flywheelv2 flywheelv2 = new Flywheelv2();
    private Follower follower;
    private final PoseFactory p = PoseFactory.degrees();
    public Pose cornerPose = p.of(8.6915 + 1.25 ,8.15221 + 1.25, 90);
    public Pose otherPose = p.of(144-(8.6915 + 1.25), 144 - (8.15221 + 1.25), 90);
    private HiveCords targetHive = HiveCords.BLUE_AUDIENCE;
    private List<LynxModule> allHubs;
    TelemetryManager panelsTelemetry;
    private ElapsedTime elapsedTime;
    private int loopCount = 0;
    @Override
    public void init() {
        allHubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : allHubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }

        intake.init(hardwareMap);
        drive.init(hardwareMap);
        transfer.init(hardwareMap);
        turret.init(hardwareMap);
        shoot.init(hardwareMap);
        follower = Constants.create(hardwareMap);
        follower.setPose(otherPose);
        hood.init(hardwareMap);
        flywheelv2.init(hardwareMap);

        elapsedTime = new ElapsedTime();
        panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();
    }

    @Override
    public void start() {
        turret.start();
        elapsedTime.reset();
    }

    @Override
    public void loop() {
        for (LynxModule hub : allHubs) {
            hub.clearBulkCache();
        }

        /// Update all Localization
        follower.update();


        /// Drive
        double forward = -gamepad1.left_stick_y;
        double strafe = gamepad1.left_stick_x;
        double rotate = gamepad1.right_stick_x;

        drive.drive(forward, strafe, rotate);


        ///Intake
        intake.intake(gamepad1.right_trigger);


        /// Hive Selection
        targetHive = targetHive.opposite(gamepad1.leftBumperWasPressed());


        /// Shooter Calculations
        shooterAnswers = Shooterv2.calculateShot(follower, targetHive);


        /// Turret
        double xD = targetHive.xDistanceTo(follower.pose());
        double yD = targetHive.yDistanceTo(follower.pose());
        double hD = Math.toDegrees(follower.pose().heading());

        //turret.rotate(xD, yD, hD, shooterAnswers.turretOffset);
        hood.adjust(shooterAnswers.servoPos);
        /// Shoot
        shoot.shoot(true, shooterAnswers.rpm);
        flywheelv2.setRPM(shooterAnswers.rpm);

        loopCount++;
        double overallAvgMs = elapsedTime.milliseconds() / loopCount;

        panelsTelemetry.debug("Average Loop Time ms: " + overallAvgMs);
        panelsTelemetry.addLine("----------------------------------------");
        panelsTelemetry.debug("Target RPM:" + shooterAnswers.rpm);
        panelsTelemetry.debug("Current RPM: " + flywheelv2.getRPM());
        panelsTelemetry.addLine("----------------------------------------");
        panelsTelemetry.debug("X Distance: " + xD);
        panelsTelemetry.debug("Y Distance: " + yD);
        panelsTelemetry.debug("Heading: " + hD);
        panelsTelemetry.update(telemetry);
    }
}