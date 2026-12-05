package org.firstinspires.ftc.teamcode.Auto;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

@Autonomous(name = "BaseAutoShoot", group = "TankDrive")
public class BaseAutoShoot extends LinearOpMode {

    // Drivetrain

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


    }
}