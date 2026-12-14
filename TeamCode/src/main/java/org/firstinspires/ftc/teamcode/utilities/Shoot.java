package org.firstinspires.ftc.teamcode.utilities;

import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.peregrine.core.utilities.Task;

public abstract class Shoot extends Task {
    public abstract void setHivePose(Pose2D hivePose);
    public abstract Pose2D getHivePose();
}
