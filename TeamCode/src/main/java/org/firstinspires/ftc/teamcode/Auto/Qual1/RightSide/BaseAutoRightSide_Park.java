package org.firstinspires.ftc.teamcode.Auto.Qual1.RightSide;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

// THIS IS AN OUTDATE FILE AND SHOULD NOT BE USED AS A LEARNING EXAMPLE
@Autonomous(name = "BaseAutoRightSide_Park", group = "TankDrive")
public class BaseAutoRightSide_Park extends LinearOpMode {

    // Drivetrain
    private DcMotorEx leftBack, rightBack, leftFront, rightFront;
    private double motorVelocity = 2464.0; // Max velocity: 2464.0

    //Mechanisms
    private DcMotor outtake;
    private Servo transfer;
    private DcMotor intake;

    private double outtakePercentVelocity = 0.63; // Change as needed
    private double transferRestPosition = 0.543; // Change as needed
    private double intakePercentVelocity = 0.67;  // Change as needed
    private double amount = 0.01;
    private double transferPosition = transferRestPosition;
    private double transferUp = 0.2185;
    private double transferDown = 0.543;

    @Override
    public void runOpMode() throws InterruptedException {
        // Drivetrain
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



        // Mechanisms
        outtake = hardwareMap.get(DcMotor.class, "outtake");
        transfer = hardwareMap.get(Servo.class, "transfer");
        intake = hardwareMap.get(DcMotor.class, "intake");

        //outtake.setDirection(DcMotorSimple.Direction.REVERSE);  // if applicable
        //intake.setDirection(DcMotorSimple.Direction.REVERSE);   // if applicable
        //transfer.setDirection(Servo.Direction.REVERSE;          // if applicable

        outtake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        outtake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        telemetry.addLine("Initialized!");

        waitForStart();

        //DriveTrain
        leftFront.setVelocity(motorVelocity);
        leftBack.setVelocity(motorVelocity);
        rightFront.setVelocity(motorVelocity);
        rightBack.setVelocity(motorVelocity);

        sleep(200);

        leftFront.setVelocity(0);
        leftBack.setVelocity(0);
        rightFront.setVelocity(0);
        rightBack.setVelocity(0);

        //Mechanisms
        outtake.setPower(outtakePercentVelocity);

        sleep(300);

        for(int i=0; i<5; i++){

            if (i==4) {
                intake.setPower(intakePercentVelocity);
                sleep(600);
                intake.setPower(0);
                sleep(600);
            }

            while (transferPosition > transferUp) {
                transferPosition -= amount;
                transfer.setPosition(transferPosition);
            }

            sleep(200);

            while (transferPosition < transferDown) {
                transferPosition += amount;
                transfer.setPosition(transferPosition);
            }

            sleep(600);
        }
        sleep(300);

        outtake.setPower(0);

        //DriveTrain
        //turning
        leftFront.setVelocity(-motorVelocity);
        leftBack.setVelocity(-motorVelocity);
        rightFront.setVelocity(motorVelocity);
        rightBack.setVelocity(motorVelocity);

        sleep(370);

        leftFront.setVelocity(motorVelocity);
        leftBack.setVelocity(motorVelocity);
        rightFront.setVelocity(motorVelocity);
        rightBack.setVelocity(motorVelocity);

        sleep(400);

        leftFront.setVelocity(motorVelocity);
        leftBack.setVelocity(motorVelocity);
        rightFront.setVelocity(-motorVelocity);
        rightBack.setVelocity(-motorVelocity);

        sleep(250);

        leftFront.setVelocity(motorVelocity);
        leftBack.setVelocity(motorVelocity);
        rightFront.setVelocity(motorVelocity);
        rightBack.setVelocity(motorVelocity);

        sleep(1950);

        leftFront.setVelocity(0);
        leftBack.setVelocity(0);
        rightFront.setVelocity(0);
        rightBack.setVelocity(0);
    }

}