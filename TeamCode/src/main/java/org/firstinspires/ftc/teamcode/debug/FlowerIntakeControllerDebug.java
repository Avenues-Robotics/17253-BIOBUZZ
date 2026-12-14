package org.firstinspires.ftc.teamcode.debug;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.peregrine.core.tasks.TeleopTask;
import org.firstinspires.ftc.teamcode.peregrine.core.utilities.PeregrineOpMode;
import org.firstinspires.ftc.teamcode.peregrine.core.utilities.Task;
import org.firstinspires.ftc.teamcode.tasks.FlowerIntakeController;

@TeleOp
public class FlowerIntakeControllerDebug extends PeregrineOpMode {
    @Override
    public Pose2D startingPose() {
        return null;
    }

    @Override
    public Task defineTasks() {
        return new TeleopTask(this, new FlowerIntakeController(this),
                () -> gamepad1.a, false);
    }

    @Override
    public void initStart() {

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

    @Override
    public boolean buildOptimalityEngine() {
        return false;
    }
}
