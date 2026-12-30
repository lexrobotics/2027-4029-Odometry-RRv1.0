package org.firstinspires.ftc.teamcode.TeleOp.Qual1;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

// THIS IS AN OUTDATE FILE AND SHOULD NOT BE USED AS A LEARNING EXAMPLE
@TeleOp(name = "Qual1TeleOp", group = "TankDrive")
public class Qual1TeleOp extends  LinearOpMode{

    // Drivetrain
    private DcMotorEx leftBack, rightBack, leftFront, rightFront;
    private double motorVelocity = 2464.0; // Max velocity: 2464.0
    private boolean slowMode = false;

    //Mechanisms
    private DcMotor outtake;
    private DcMotor intake;
    private Servo transfer;

    private double outtakePercentVelocity = 0.63; // Change as needed
    private double intakePercentVelocity = 0.63;  // Change as needed original: 0.63
    private double transferRestPosition = 0.543; // Change as needed
    private double amount = 0.01;
    private double transferPosition = transferRestPosition;
    private double transferUp = 0.2185;
    private double transferDown = 0.543;

    @Override
    public void runOpMode() throws  InterruptedException {
        // Drivetrain
        // The config and variable names are set to match Roadrunner's defaults
        leftFront = hardwareMap.get(DcMotorEx.class, "leftFront"); // Left front motor
        leftBack = hardwareMap.get(DcMotorEx.class, "leftBack"); // Left back motor
        rightFront = hardwareMap.get(DcMotorEx.class, "rightFront"); // Right front motor
        rightBack = hardwareMap.get(DcMotorEx.class, "rightBack"); // Right back motor

        // Reverses the necessary wheel motors so that they move in the same direction (forward when positive power is given
        leftFront.setDirection(DcMotorSimple.Direction.REVERSE);
        rightBack.setDirection(DcMotorSimple.Direction.REVERSE);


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
        intake = hardwareMap.get(DcMotor.class, "intake");
        transfer = hardwareMap.get(Servo.class, "transfer");

        //outtake.setDirection(DcMotorSimple.Direction.REVERSE);  // if applicable
        //intake.setDirection(DcMotorSimple.Direction.REVERSE);   // if applicable
        //transfer.setDirection(Servo.Direction.REVERSE;          // if applicable

        outtake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        outtake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        transfer.setPosition(transferPosition);

        telemetry.addLine("Initialized!");

        waitForStart();

        while(opModeIsActive()){

            // Drivetrain
            double leftStickX = -gamepad1.left_stick_x;
            double leftStickY = gamepad1.left_stick_y; // Reversed because the y-stick has up as negative y-values and down as positive y-values
            // double rightStickX = gamepad1.right_stick_x;
            // double rightStickY = gamepad1.right_stick_y; // Reversed because the y-stick has up as negative y-values and down as positive y-values

            double leftPower = leftStickY + leftStickX;
            double rightPower = leftStickY - leftStickX;

            double biggerPower = Math.max(Math.abs(leftPower), Math.abs(rightPower));

            if(biggerPower > 1.0){
                leftPower /= biggerPower;
                rightPower /= biggerPower;
            }

            if(gamepad1.left_trigger_pressed) {
                if(slowMode == true) {
                    slowMode = false;
                }
                else if(slowMode == false){
                    slowMode = true;
                }
            }

            if(gamepad1.right_trigger_pressed){
                slowMode = false;
            }
            if(slowMode == true){ // Slow mode
                leftFront.setVelocity(motorVelocity * leftPower / 10);
                leftBack.setVelocity(motorVelocity * leftPower / 10);

                rightFront.setVelocity(motorVelocity * rightPower / 10);
                rightBack.setVelocity(motorVelocity * rightPower / 10);
            }
            else if(slowMode == false){ // Fast mode
                leftFront.setVelocity(motorVelocity * leftPower);
                leftBack.setVelocity(motorVelocity * leftPower);

                rightFront.setVelocity(motorVelocity * rightPower);
                rightBack.setVelocity(motorVelocity * rightPower);
            }

            // Mechanisms
            if(gamepad2.right_trigger > 0.5){
                outtake.setPower(outtakePercentVelocity);
            } else {
                outtake.setPower(0);

            }

            if(gamepad2.left_trigger > 0.5){
                intake.setPower(intakePercentVelocity);
            } else if(gamepad2.a){
                intake.setPower(-intakePercentVelocity);
            } else{
                intake.setPower(0);
            }

            if(gamepad2.right_bumper){
                transferPosition += amount;
                transferPosition = Math.min(transferDown, transferPosition);
                transfer.setPosition(transferPosition);
            } else if(gamepad2.left_bumper){
                transferPosition -= amount;
                transferPosition = Math.max(transferUp, transferPosition);
                transfer.setPosition(transferPosition);
            }

            telemetry.addData("Position", transferPosition);
            telemetry.update();

            telemetry.addData("Motor Type",leftFront.getMotorType().getName());
            telemetry.addData("Orientation", leftFront.getMotorType().getOrientation());
            telemetry.addData("Direction", leftFront.getDirection());
            telemetry.update();
        }

    }
}