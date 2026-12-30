package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Mechanisms.TankDrivetrain;
import org.firstinspires.ftc.teamcode.Mechanisms.Mechanisms;

// All mechanisms are created in the Mechanisms.java class (imported above) in the Mechanisms package (folder) but these imports are still here just in case:
/*
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
*/

// This is a Base TeleOp for a Tank Drivetrain using 4 motors (but maybe more wheels)
// Edit the mechanism code as necessary (here, in your Mechanisms.java class, and in whatever other OpMode classes you are working on)
// Edit the drivetrain stuff too if necessary, but notify the other software members first
@TeleOp(name = "BaseTankTeleOp", group = "TankDrive")
public class BaseTankTeleOp extends  LinearOpMode{

    TankDrivetrain drive;
    Mechanisms mechanisms;

    @Override
    public void runOpMode() throws  InterruptedException {
        drive = new TankDrivetrain(hardwareMap, telemetry);
        drive.init();
        mechanisms = new Mechanisms(hardwareMap, telemetry);
        mechanisms.init();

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
                if(drive.slowMode == true) {
                    drive.slowMode = false;
                }
                else if(drive.slowMode == false){
                    drive.slowMode = true;
                }
            }

            if(gamepad1.right_trigger_pressed){
                drive.slowMode = false;
            }
            if(drive.slowMode == true){ // Slow mode
                drive.leftFront.setVelocity(drive.motorVelocity * leftPower / 10);
                drive.leftBack.setVelocity(drive.motorVelocity * leftPower / 10);

                drive.rightFront.setVelocity(drive.motorVelocity * rightPower / 10);
                drive.rightBack.setVelocity(drive.motorVelocity * rightPower / 10);
            }
            else if(drive.slowMode == false){ // Fast mode
                drive.leftFront.setVelocity(drive.motorVelocity * leftPower);
                drive.leftBack.setVelocity(drive.motorVelocity * leftPower);

                drive.rightFront.setVelocity(drive.motorVelocity * rightPower);
                drive.rightBack.setVelocity(drive.motorVelocity * rightPower);
            }

            // Mechanisms
            if(gamepad2.right_trigger > 0.5){
                mechanisms.outtake.setPower(mechanisms.outtakePercentVelocity);
            } else {
                mechanisms.outtake.setPower(0);

            }

            if(gamepad2.left_trigger > 0.5){
                mechanisms.intake.setPower(mechanisms.intakePercentVelocity);
            } else if(gamepad2.a){
                mechanisms.intake.setPower(-mechanisms.intakePercentVelocity);
            } else{
                mechanisms.intake.setPower(0);
            }

            if(gamepad2.right_bumper){
                mechanisms.transferPosition += mechanisms.servoShiftAmount;
                mechanisms.transferPosition = Math.min(mechanisms.transferDownPos, mechanisms.transferPosition);
                mechanisms.transfer.setPosition(mechanisms.transferPosition);
            } else if(gamepad2.left_bumper){
                mechanisms.transferPosition -= mechanisms.servoShiftAmount;
                mechanisms.transferPosition = Math.max(mechanisms.transferUpPos, mechanisms.transferPosition);
                mechanisms.transfer.setPosition(mechanisms.transferPosition);
            }

            telemetry.addData("Transfer Position", mechanisms.transferPosition);

            // TO DO: Delete this telemetry? Not very useful?
            //telemetry.addData("Motor Type", drive.leftFront.getMotorType().getName());
            //telemetry.addData("Orientation", drive.leftFront.getMotorType().getOrientation());
            //telemetry.addData("Direction", drive.leftFront.getDirection());
            telemetry.update();
        }
    }
}