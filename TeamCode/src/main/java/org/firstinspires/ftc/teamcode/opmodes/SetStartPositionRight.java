package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.peregrine.core.tasks.WaitTask;
import org.firstinspires.ftc.teamcode.peregrine.core.utilities.PeregrineOpMode;
import org.firstinspires.ftc.teamcode.peregrine.core.utilities.Task;

@Autonomous(name = "Set Position Right", group = "AAA setup")
public class SetStartPositionRight extends PeregrineOpMode {
    @Override
    public Pose2D startingPose() {
        return new Pose2D(DistanceUnit.CM, 161.474, -33.778, AngleUnit.RADIANS, Math.PI);
    }

    @Override
    public Task defineTasks() {
        return new WaitTask(this, 500);
    }

    @Override
    public void initStart() {
        hardware.declinationMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        hardware.declinationMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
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
