package org.firstinspires.ftc.teamcode.tasks;

import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.peregrine.core.annotations.Ends;
import org.firstinspires.ftc.teamcode.peregrine.core.utilities.PeregrineOpMode;
import org.firstinspires.ftc.teamcode.peregrine.core.utilities.Task;

@Ends
public class Relocalizer extends Task {

    Pose2D newPose;

    public Relocalizer(PeregrineOpMode opMode, Pose2D newPose) {
        this.opMode = opMode;
        this.newPose = newPose;
    }

    @Override
    public boolean run() {
        opMode.localizer.setPose(newPose);
        return true;
    }

    @Override
    public void end() {

    }

    @Override
    public Task reset() {
        return new Relocalizer(opMode, newPose);
    }
}
