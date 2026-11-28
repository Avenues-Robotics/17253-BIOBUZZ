package org.firstinspires.ftc.teamcode.tasks;

import org.firstinspires.ftc.teamcode.peregrine.core.utilities.PeregrineOpMode;
import org.firstinspires.ftc.teamcode.peregrine.core.utilities.Task;

public class Relocalizer extends Task {

    public Relocalizer(PeregrineOpMode opMode) {
        this.opMode = opMode;
    }

    @Override
    public boolean run() {



        return false;
    }

    @Override
    public void end() {

    }

    @Override
    public Task reset() {
        return new Relocalizer(opMode);
    }
}
