package org.firstinspires.ftc.teamcode.tasks;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.peregrine.core.utilities.PeregrineOpMode;
import org.firstinspires.ftc.teamcode.peregrine.core.utilities.Task;
import org.firstinspires.ftc.teamcode.peregrine.editables.RobotParams;

/**
 * <h3>Holds the launcher flywheel at a target velocity.</h3>
 *
 * <p>The velocity loop itself runs on the hub's built-in motor controller, using the PIDF
 * coefficients Hardware sets from RobotParams. This task only passes the target along with
 * {@link #setVtarg(double)}, reports the measured velocity to telemetry, and stops the flywheel
 * when it ends. It never finishes on its own.</p>
 */
public class LauncherVelocityController extends Task {

    public double Vtarg;

    double p;
    double i;

    ElapsedTime dt;

    /**
     * @param opMode the opMode whose {@code hardware.flywheel} this task drives
     */
    public LauncherVelocityController(PeregrineOpMode opMode) {
        this.opMode = opMode;
        Vtarg = 0;

        p = 0;
        i = 0;
    }

    /**
     * Sets the flywheel's target velocity. It takes effect immediately, without waiting for run().
     *
     * @param Vtarg target velocity in encoder ticks per second
     */
    public void setVtarg(double Vtarg){
        this.Vtarg = Vtarg;
    }

    /**
     * Reports the flywheel's measured velocity (ticks per second) to telemetry.
     *
     * @return always false, this task never finishes on its own
     */
    @Override
    public boolean run() {
        if(dt == null) dt = new ElapsedTime();
        opMode.globalVariables.turretVelocityErrorTPS = -opMode.hardware.flywheel.getVelocity() + Vtarg;
        i += opMode.globalVariables.turretVelocityErrorTPS * dt.seconds();
        p = opMode.globalVariables.turretVelocityErrorTPS;
        opMode.hardware.flywheel.setPower(p*RobotParams.flywheelP+i*RobotParams.flywheelI);
        opMode.telem.addData("Current Velocity", opMode.hardware.flywheel.getVelocity());
        dt.reset();
        return false;
    }

    /** Stops the flywheel by setting its target velocity to 0. */
    @Override
    public void end() {
        opMode.hardware.flywheel.setPower(0);
    }

    /**
     * @return a new LauncherVelocityController for the same opMode. The flywheel's current target
     * velocity is not cleared.
     */
    @Override
    public Task reset() {
        return new LauncherVelocityController(opMode);
    }
}
