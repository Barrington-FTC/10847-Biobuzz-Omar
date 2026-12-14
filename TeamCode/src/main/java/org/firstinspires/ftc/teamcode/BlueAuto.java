package org.firstinspires.ftc.teamcode;

import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.Mechanisims.Flywheelv2;
import org.firstinspires.ftc.teamcode.Mechanisims.Hood;
import org.firstinspires.ftc.teamcode.Mechanisims.Intake;
import org.firstinspires.ftc.teamcode.Mechanisims.Transfer;
import org.firstinspires.ftc.teamcode.Mechanisims.Turretv4;
import org.firstinspires.ftc.teamcode.Subsystems.Shoot;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.List;

@Autonomous
public class BlueAuto extends OpMode {
    Intake intake = new Intake();
    Transfer transfer = new Transfer();
    Turretv4 turret = new Turretv4();
    Shooterv2.ShooterAnswers shooterAnswers;
    Shoot shoot = new Shoot();
    Hood hood = new Hood();
    Flywheelv2 flywheelv2 = new Flywheelv2();
    private Follower follower;
    private final PoseFactory p = PoseFactory.degrees();
    Pose blueStart = new Pose(8.15221 + 1.25, 51.308, 90);
    private HiveCords targetHive = HiveCords.BLUE_AUDIENCE;
    private List<LynxModule> allHubs;
    TelemetryManager panelsTelemetry;
    @Override
    public void init() {
        allHubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : allHubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }

        intake.init(hardwareMap);
        transfer.init(hardwareMap);
        turret.init(hardwareMap);
        shoot.init(hardwareMap);
        follower = Constants.create(hardwareMap);
        follower.setPose(blueStart);
        hood.init(hardwareMap);
        flywheelv2.init(hardwareMap);
        panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();
    }

    @Override
    public void start() {
        turret.start();
    }

    @Override
    public void loop() {
        for (LynxModule hub : allHubs) {
            hub.clearBulkCache();
        }

        /// Update all Localization
        follower.update();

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

    }
}

