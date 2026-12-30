package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;


@TeleOp
public class LimeLightTest extends LinearOpMode {

    private FunkyApril limeLight = new FunkyApril(telemetry);
    private Servo cameraServo;

    private double cameraPosUp = 0.564;
    private double cameraPosDown = 0.243;

    @Override
    public void runOpMode() throws InterruptedException {
        limeLight.init(hardwareMap);

        cameraServo = hardwareMap.get(Servo.class, "cameraServo");
        cameraServo.setPosition(cameraPosDown);

        waitForStart();
        while(opModeIsActive()){
            limeLight.loop();
            sleep(30);
        }



        limeLight.stop();
    }
}
