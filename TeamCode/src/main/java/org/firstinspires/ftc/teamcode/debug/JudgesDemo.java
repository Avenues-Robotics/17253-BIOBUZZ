package org.firstinspires.ftc.teamcode.debug;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.peregrine.core.tasks.ParallelTask;
import org.firstinspires.ftc.teamcode.peregrine.core.utilities.PeregrineOpMode;
import org.firstinspires.ftc.teamcode.peregrine.core.utilities.Task;
import org.firstinspires.ftc.teamcode.peregrine.editables.GlobalVariables;
import org.firstinspires.ftc.teamcode.tasks.ShootOnTheMove;
import org.firstinspires.ftc.teamcode.tasks.ShootPoseSupplier;
import org.firstinspires.ftc.teamcode.tasks.TransferController;
import org.firstinspires.ftc.teamcode.utilities.Shoot;

@TeleOp
public class JudgesDemo extends PeregrineOpMode {

    @Override
    public Pose2D startingPose() {
        return null;
    }

    @Override
    public Task defineTasks() {
        Shoot shoot = new ShootOnTheMove(this);
        TransferController transferController = new TransferController(this, 1);
        ShootPoseSupplier poseSupplier = new ShootPoseSupplier(this, shoot);

        return new ParallelTask(shoot, transferController, poseSupplier);
    }

    @Override
    public void initStart() {
        globalVariables.alliance = GlobalVariables.Alliance.BLUE;
        hardware.flywheel.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    }

    @Override
    public void initLoop() {

    }

    @Override
    public void mainStart() {

    }

    @Override
    public void mainLoop() {

    }

    @Override
    public void end() {

    }
}
