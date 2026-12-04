package org.firstinspires.ftc.teamcode.opmodes;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.peregrine.core.tasks.InstantTask;
import org.firstinspires.ftc.teamcode.peregrine.core.tasks.ParallelRaceTask;
import org.firstinspires.ftc.teamcode.peregrine.core.tasks.ParallelTask;
import org.firstinspires.ftc.teamcode.peregrine.core.tasks.SeriesTask;
import org.firstinspires.ftc.teamcode.peregrine.core.tasks.TeleopMovement;
import org.firstinspires.ftc.teamcode.peregrine.core.tasks.TeleopTask;
import org.firstinspires.ftc.teamcode.peregrine.core.tasks.WaitTask;
import org.firstinspires.ftc.teamcode.peregrine.core.utilities.PeregrineOpMode;
import org.firstinspires.ftc.teamcode.peregrine.core.utilities.Task;
import org.firstinspires.ftc.teamcode.peregrine.editables.GlobalVariables;
import org.firstinspires.ftc.teamcode.peregrine.editables.RobotParams;
import org.firstinspires.ftc.teamcode.tasks.BlockerController;
import org.firstinspires.ftc.teamcode.tasks.FiringSequence;
import org.firstinspires.ftc.teamcode.tasks.FlowerIntakeController;
import org.firstinspires.ftc.teamcode.tasks.LocalizationOffsetor;
import org.firstinspires.ftc.teamcode.tasks.Relocalizer;
import org.firstinspires.ftc.teamcode.tasks.SOTMPoseSupplier;
import org.firstinspires.ftc.teamcode.tasks.ShootOffTheMove;
import org.firstinspires.ftc.teamcode.tasks.ShootOnTheMove;
import org.firstinspires.ftc.teamcode.tasks.TransferController;

/**
 * Red alliance teleop. The driver drives with gamepad1, the launcher aims and spins up on its own
 * with shooting on the move, and holding the right trigger fires a volley.
 *
 * <p>The transfer runs constantly in the background, except while a firing sequence is running.</p>
 */
@TeleOp
@Config
public class RedTeleop extends PeregrineOpMode {

    // True while a firing sequence is running, which pauses the background transfer.
    boolean sequenceActive;
    // How long to wait after pausing the background transfer before opening the blocker.
    public static int windDownDelay = 100;//ms
    // How long after the blocker starts opening to start feeding balls.
    public static int blockerDelay = 100; //ms

    // How long the blocker stays open per volley, in ms.
    public static int launchDuration = 500;

    public static double transferSpeed = 1;

    ElapsedTime cycleTime;

    /** @return the field origin; teleop doesn't assume a known start */
    @Override
    public Pose2D startingPose() {
        return new Pose2D(DistanceUnit.CM, 161.474, -33.778, AngleUnit.RADIANS, Math.PI);
    }
    @Override
    public boolean buildOptimalityEngine() { // SHOULD WORK WITHOUT SD CARD cause i made the method public instead of protected in calibration and paregrine opmode
        return false;
    }

    /**
     * Builds the teleop tasks.
     *
     * @return a ParallelTask of driving, shooting on the move, and the transfer controls
     */
    @Override
    public Task defineTasks() {
        ShootOnTheMove shootOnTheMove = new ShootOnTheMove(this);
        SOTMPoseSupplier sotmPoseSupplier = new SOTMPoseSupplier(this, shootOnTheMove);

        Task relocalizer = new TeleopTask(this, new Relocalizer(this,
                new Pose2D(DistanceUnit.CM, 31.376, -152.111, AngleUnit.RADIANS, Math.PI/2)),
                () -> gamepad1.dpad_down, true);

        // Runs the transfer constantly, except while a firing sequence is running.
        Task transferController = new TeleopTask(this,
                new TransferController(this, transferSpeed),
                () -> gamepad1.right_bumper || gamepad1.left_bumper,
                false);

        Task reverseTransferController = new TeleopTask(this,
                new TransferController(this, -transferSpeed),
                () -> gamepad1.left_trigger > 0.7,
                false);

        Task teleopMovement = new TeleopMovement(this);

        Task flowerIntakeController = new TeleopTask(this,
                new FlowerIntakeController(this),
                () -> gamepad1.left_bumper,
                false);

        // Fires a volley when the right trigger is pressed. Same steps as FiringSequence, but uses this
        // opmode's own sequenceActive flag and Dashboard-tunable delays.
        TeleopTask transferSequence = new TeleopTask (
                this,
                new FiringSequence(this),

                () -> gamepad1.right_trigger>0.7
//                        && Math.abs(globalVariables.turretVelocityErrorTPS) < 25
//                        && Math.abs(globalVariables.turretHeadingErrorRad) < 0.05
                ,true);

        return new ParallelTask(
                sotmPoseSupplier,
                shootOnTheMove,
                transferSequence,
                transferController,
                reverseTransferController,
                teleopMovement,
                flowerIntakeController,
                relocalizer
        );
    }

    /** Closes the blocker and sets the alliance to red so the right hive is targeted. */
    @Override
    public void initStart() {
        hardware.blocker.setPosition(RobotParams.positionBlockerClosed);
        hardware.flowerIntake.setPosition(RobotParams.positionFlowerIntakeClosed);
        globalVariables.alliance = GlobalVariables.Alliance.BLUE;
        hardware.declinationMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        hardware.declinationMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    @Override
    public void initLoop() {

    }

    @Override
    public void mainStart() {
        cycleTime = new ElapsedTime();
    }

    @Override
    public void mainLoop() {
        telem.addData("Cycle Time", cycleTime.milliseconds());
        cycleTime.reset();
    }

    @Override
    public void end() {

    }

}
