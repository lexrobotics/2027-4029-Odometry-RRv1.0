package org.firstinspires.ftc.teamcode.NonRRTesting;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

@TeleOp
public class ServoTest extends LinearOpMode{

    Servo testServo;
    double position = 0.0;
    double servoShiftAmount = 0.0005;

    @Override
    public void runOpMode() throws InterruptedException {
        testServo = hardwareMap.get(Servo.class, "testServo");
        testServo.setPosition(0.0);

        waitForStart();
        while(opModeIsActive()) {
            if (position < 1.0 && gamepad2.right_bumper) {
                position += servoShiftAmount;
            } else if (position > 0.0 && gamepad2.left_bumper) {
                position -= servoShiftAmount;
            }

            testServo.setPosition(position);
            telemetry.addData("Position", position);
            telemetry.update();
        }
    }
}
