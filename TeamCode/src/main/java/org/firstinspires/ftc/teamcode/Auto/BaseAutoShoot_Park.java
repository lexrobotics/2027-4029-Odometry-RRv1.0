package org.firstinspires.ftc.teamcode.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

@Autonomous(name = "BaseAutoShoot_Park", group = "TankDrive")
public class BaseAutoShoot_Park extends LinearOpMode {

    // Drivetrain
    leftFront = hardwareMap.get(DcMotorEx.class, "leftFront"); // Left front motor
    leftBack = hardwareMap.get(DcMotorEx.class, "leftBack"); // Left back motor
    rightFront = hardwareMap.get(DcMotorEx.class, "rightFront"); // Right front motor
    rightBack = hardwareMap.get(DcMotorEx.class, "rightBack"); // Right back motor

    // Reverses the necessary wheel motors so that they move in the same direction (forward when positive power is given)
        rightBack.setDirection(DcMotorSimple.Direction.REVERSE);
        leftFront.setDirection(DcMotorSimple.Direction.REVERSE);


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
    //Mechanisms
    private DcMotor outtake;
    private Servo transfer;

    private double outtakePercentVelocity = .56; // Change as needed
    private double transferRestPosition = 0.7215; // Change as needed
    private double amount = 0.01;
    private double transferPosition = transferRestPosition;
    private double transferUp = 0.3515;
    private double transferDown = 0.7715;

    @Override
    public void runOpMode() throws InterruptedException {
        // Drivetrain
        leftFront = hardwareMap.get(DcMotorEx.class, "leftFront"); // Left front motor
        leftBack = hardwareMap.get(DcMotorEx.class, "leftBack"); // Left back motor
        rightFront = hardwareMap.get(DcMotorEx.class, "rightFront"); // Right front motor
        rightBack = hardwareMap.get(DcMotorEx.class, "rightBack"); // Right back motor

        // Reverses the necessary wheel motors so that they move in the same direction (forward when positive power is given)
        rightBack.setDirection(DcMotorSimple.Direction.REVERSE);
        leftFront.setDirection(DcMotorSimple.Direction.REVERSE);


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
        outtake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        outtake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        telemetry.addLine("Initialized!");

        waitForStart();

        // Mechanisms
        outtake.setPower(outtakePercentVelocity);

        sleep(500);

        for(int i=0; i<5; i++){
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

        // Drivetrain


    }
}