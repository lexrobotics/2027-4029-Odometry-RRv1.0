package org.firstinspires.ftc.teamcode.Auto.Scrimage;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

// THIS IS AN OUTDATE FILE AND SHOULD NOT BE USED AS A LEARNING EXAMPLE
@Autonomous(name = "BaseAuto", group = "TankDrive")
public class BaseAuto extends LinearOpMode {

    // Drivetrain
    private DcMotorEx leftBack, rightBack, leftFront, rightFront;
    private double motorVelocity = 2464.0;

//    //Mechanisms


    @Override
    public void runOpMode() throws InterruptedException {
        // Drivetrain
        // The config and variable names are set to match Roadrunner's defaults
        leftFront = hardwareMap.get(DcMotorEx.class, "leftFront"); // Left front motor
        leftBack = hardwareMap.get(DcMotorEx.class, "leftBack"); // Left back motor
        rightFront = hardwareMap.get(DcMotorEx.class, "rightFront"); // Right front motor
        rightBack = hardwareMap.get(DcMotorEx.class, "rightBack"); // Right back motor

        // Reverses the necessary wheel motors so that they move in the same direction (forward when positive power is given)
        rightFront.setDirection(DcMotorSimple.Direction.REVERSE);
        leftBack.setDirection(DcMotorSimple.Direction.REVERSE);


        // Sets all the wheel motors to stop moving immediately instead of gently slowing down when the power is 0
        leftFront.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        leftBack.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        rightBack.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);

        //
        leftFront.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        leftBack.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        rightFront.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        rightBack.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);

//        // Mechanisms


        telemetry.addLine("Initialized!");

        waitForStart();

        // Drivetrain
        // turning 45 deg to the right
        leftFront.setVelocity(motorVelocity);
        leftBack.setVelocity(motorVelocity);
        rightFront.setVelocity(-motorVelocity);
        rightBack.setVelocity(-motorVelocity);

        sleep(600);

        // going forward to loading zone
        leftFront.setVelocity(motorVelocity);
        leftBack.setVelocity(motorVelocity);
        rightFront.setVelocity(motorVelocity);
        rightBack.setVelocity(motorVelocity);

        sleep(600);
        leftFront.setVelocity(0);
        leftBack.setVelocity(0);
        rightFront.setVelocity(0);
        rightBack.setVelocity(0);

//      // Mechanisms

    }
}