package org.firstinspires.ftc.teamcode.debug;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.peregrine.core.tasks.TeleopMovement;
import org.firstinspires.ftc.teamcode.peregrine.core.utilities.PeregrineOpMode;
import org.firstinspires.ftc.teamcode.peregrine.core.utilities.Task;

@TeleOp
public class RelocalizationAccuracyDebug extends PeregrineOpMode {

    boolean dpad_down_prev = true;

    @Override
    public Pose2D startingPose() {
        return new Pose2D(DistanceUnit.CM, 0, 0, AngleUnit.RADIANS, 0);
    }

    @Override
    public Task defineTasks() {
        TeleopMovement movement = new TeleopMovement(this);

        return movement;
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
        if (gamepad1.dpad_down && !dpad_down_prev) {
            telem.addData("x", localizer.getPose().getX(DistanceUnit.CM));
            telem.addData("y", localizer.getPose().getY(DistanceUnit.CM));
            telem.addData("h", localizer.getPose().getHeading(AngleUnit.RADIANS));
        }
        dpad_down_prev = gamepad1.dpad_down;
    }

    @Override
    public void end() {

    }
}
