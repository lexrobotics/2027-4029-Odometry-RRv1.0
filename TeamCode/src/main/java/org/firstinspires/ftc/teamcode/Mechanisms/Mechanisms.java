package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;

// THIS IS A CUSTOM-MADE FILE (NOT PART OF THE FTC SDK)
// This is the set-up code for your mechanisms
// Edit the mechanism code as necessary (here and in whatever OpMode (TeleOp or Auto) classes you are working on)
public class Mechanisms {
    private HardwareMap hardwareMap;
    private Telemetry telemetry; // Unused for now

    //Mechanisms
    public DcMotor outtake;
    public DcMotor intake;
    public Servo transfer;

    // Mechanism Properties
    // Outtake
    public double outtakePercentVelocity = 0.63; // Change as needed
    // Intake
    public double intakePercentVelocity = 0.63;  // Change as needed original: 0.63
    // Transfer
    public double servoShiftAmount = 0.01;
    public double transferUpPos = 0.2185;
    public double transferDownPos = 0.543;
    public double transferPosition = transferDownPos;

    public Mechanisms(HardwareMap hwMap, Telemetry telemetry){
        this.hardwareMap = hwMap;
        this.telemetry = telemetry;
    }
    public void init(){
        // Mechanisms
        outtake = hardwareMap.get(DcMotor.class, "outtake");
        intake = hardwareMap.get(DcMotor.class, "intake");
        transfer = hardwareMap.get(Servo.class, "transfer");

        // Comment and uncomment as necessary
        //outtake.setDirection(DcMotorSimple.Direction.REVERSE);
        //intake.setDirection(DcMotorSimple.Direction.REVERSE);
        //transfer.setDirection(Servo.Direction.REVERSE);

        outtake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        outtake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        transfer.setPosition(transferPosition);

        telemetry.addLine("Mechanisms Initialized!");
    }
}
