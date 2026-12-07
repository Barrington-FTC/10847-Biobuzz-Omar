package org.firstinspires.ftc.teamcode;

import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Experimentation.FlywheelAdvanced.Shooterv2;
import org.firstinspires.ftc.teamcode.Experimentation.Flywheelv2;
import org.firstinspires.ftc.teamcode.Experimentation.Hood;
import org.firstinspires.ftc.teamcode.Experimentation.Shoot;
import org.firstinspires.ftc.teamcode.Experimentation.Turretv3;
import org.firstinspires.ftc.teamcode.Experimentation.HiveCords;
import org.firstinspires.ftc.teamcode.Experimentation.Intake;
import org.firstinspires.ftc.teamcode.Experimentation.MecanumDrive;
import org.firstinspires.ftc.teamcode.Experimentation.Transfer;
import org.firstinspires.ftc.teamcode.Experimentation.Turretv4;
import org.firstinspires.ftc.teamcode.Experimentation.VToRPM;
import org.firstinspires.ftc.teamcode.pedro.Constants;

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
    private HiveCords targetHive = HiveCords.BLUE_AUDIENCE;

    TelemetryManager panelsTelemetry;

    @Override
    public void init() {
        intake.init(hardwareMap);
        drive.init(hardwareMap);
        transfer.init(hardwareMap);
        turret.init(hardwareMap);
        shoot.init(hardwareMap);
        follower = Constants.create(hardwareMap);
        follower.setPose(cornerPose);
        hood.init(hardwareMap);
        flywheelv2.init(hardwareMap);
        turret.init(hardwareMap);

        panelsTelemetry = PanelsTelemetry.INSTANCE.getTelemetry();
    }

    @Override
    public void start() {
        turret.start();
    }

    @Override
    public void loop() {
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

        turret.rotate(xD, yD, hD, shooterAnswers.turretOffset);
        hood.adjust(shooterAnswers.servoPos);
        /// Shoot
        shoot.shoot(gamepad1.right_bumper);
        //flywheelv2.setRPM(shooterAnswers.rpm);








        double turretLoopMs = turret.getLoopTimeMs();
        panelsTelemetry.debug("Turret Loop (ms)", turretLoopMs);
        /// Telemetry
        telemetry.addData("target rpm", shooterAnswers.rpm);
        telemetry.addData("hood Angle", shooterAnswers.servoPos);
        telemetry.addData("Turret Offset", shooterAnswers.turretOffset);
    }
}