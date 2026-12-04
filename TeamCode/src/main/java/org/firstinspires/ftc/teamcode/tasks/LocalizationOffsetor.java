package org.firstinspires.ftc.teamcode.tasks;

import com.acmerobotics.dashboard.config.Config;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.peregrine.core.utilities.PeregrineOpMode;
import org.firstinspires.ftc.teamcode.peregrine.core.utilities.Task;
import org.firstinspires.ftc.teamcode.utilities.Shoot;

@Config
public class LocalizationOffsetor extends Task {

    Shoot shoot;

    public static double increment = 1;

    boolean dpad_right_curr = false;
    boolean dpad_right_prev = true;
    boolean dpad_left_curr = false;
    boolean dpad_left_prev = true;
    boolean dpad_up_curr = false;
    boolean dpad_up_prev = true;
    boolean dpad_down_curr = false;
    boolean dpad_down_prev = true;

    public LocalizationOffsetor(PeregrineOpMode opMode, Shoot shoot) {
        this.opMode = opMode;
        this.shoot = shoot;
    }

    @Override
    public boolean run() {
        dpad_right_curr = opMode.gamepad2.dpad_right;
        dpad_left_curr = opMode.gamepad2.dpad_left;
        dpad_up_curr = opMode.gamepad2.dpad_up;
        dpad_down_curr = opMode.gamepad2.dpad_down;

        if(dpad_right_curr && !dpad_right_prev) {
            Pose2D poseDiff = getPoseDiff();
            double d = Math.hypot(poseDiff.getX(DistanceUnit.CM), poseDiff.getY(DistanceUnit.CM));
            opMode.localizer.setOffsetX(
                    opMode.localizer.getOffsetX() - poseDiff.getY(DistanceUnit.CM) * increment / d
            );
            opMode.localizer.setOffsetY(
                    opMode.localizer.getOffsetY() + poseDiff.getX(DistanceUnit.CM) * increment / d
            );
        }

        if(dpad_left_curr && !dpad_left_prev) {
            Pose2D poseDiff = getPoseDiff();
            double d = Math.hypot(poseDiff.getX(DistanceUnit.CM), poseDiff.getY(DistanceUnit.CM));
            opMode.localizer.setOffsetX(
                    opMode.localizer.getOffsetX() + poseDiff.getY(DistanceUnit.CM) * increment / d
            );
            opMode.localizer.setOffsetY(
                    opMode.localizer.getOffsetY() - poseDiff.getX(DistanceUnit.CM) * increment / d
            );
        }

        if(dpad_up_curr && !dpad_up_prev) {
            Pose2D poseDiff = getPoseDiff();
            double d = Math.hypot(poseDiff.getX(DistanceUnit.CM), poseDiff.getY(DistanceUnit.CM));
            opMode.localizer.setOffsetX(
                    opMode.localizer.getOffsetX() + poseDiff.getX(DistanceUnit.CM) * increment / d
            );
            opMode.localizer.setOffsetY(
                    opMode.localizer.getOffsetY() + poseDiff.getY(DistanceUnit.CM) * increment / d
            );
        }

        if(dpad_down_curr && !dpad_down_prev) {
            Pose2D poseDiff = getPoseDiff();
            double d = Math.hypot(poseDiff.getX(DistanceUnit.CM), poseDiff.getY(DistanceUnit.CM));
            opMode.localizer.setOffsetX(
                    opMode.localizer.getOffsetX() - poseDiff.getX(DistanceUnit.CM) * increment / d
            );
            opMode.localizer.setOffsetY(
                    opMode.localizer.getOffsetY() - poseDiff.getY(DistanceUnit.CM) * increment / d
            );
        }

        dpad_right_prev = dpad_right_curr;
        dpad_left_prev = dpad_left_curr;
        dpad_up_prev = dpad_up_curr;
        dpad_down_prev = dpad_down_curr;

        return false;
    }

    @Override
    public void end() {

    }

    @Override
    public Task reset() {
        return new LocalizationOffsetor(opMode, shoot);
    }

    private Pose2D getPoseDiff() {
        Pose2D hivePose = shoot.getHivePose();
        Pose2D robotPose = opMode.localizer.getPose();

        return new Pose2D(DistanceUnit.CM,
                hivePose.getX(DistanceUnit.CM) - robotPose.getX(DistanceUnit.CM),
                hivePose.getY(DistanceUnit.CM) - robotPose.getY(DistanceUnit.CM),
                AngleUnit.RADIANS, -robotPose.getHeading(AngleUnit.RADIANS));
    }
}
