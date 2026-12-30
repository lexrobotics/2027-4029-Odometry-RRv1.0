package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;

import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;

// THIS IS A CUSTOM-MADE FILE (NOT PART OF THE FTC SDK)
// This is the set-up code for OpModes (TeleOp or Auto) for a Tank Drivetrain using 4 motors (but maybe more wheels)
// Edit if necessary, but notify the other software members first
public class TankDrivetrain {
    private HardwareMap hardwareMap;
    private Telemetry telemetry; // Unused for now

    // Drivetrain
    public DcMotorEx leftBack, rightBack, leftFront, rightFront;
    public double motorVelocity = 2464.0; // Max velocity: 2464.0
    public boolean slowMode = false;

    public TankDrivetrain(HardwareMap hwMap, Telemetry telemetry){
        this.hardwareMap = hwMap;
        this.telemetry = telemetry;
    }

    public void init(){
        // Drivetrain
        // The config and variable names are set to match Roadrunner's defaults
        leftFront = hardwareMap.get(DcMotorEx.class, "leftFront"); // Left front motor
        leftBack = hardwareMap.get(DcMotorEx.class, "leftBack"); // Left back motor
        rightFront = hardwareMap.get(DcMotorEx.class, "rightFront"); // Right front motor
        rightBack = hardwareMap.get(DcMotorEx.class, "rightBack"); // Right back motor

        // Reverses the necessary wheel motors so that they move in the same direction (forward when positive power is given)
        // Comment and uncomment as necessary
        leftFront.setDirection(DcMotorEx.Direction.REVERSE);
        //leftBack.setDirection(DcMotorEx.Direction.REVERSE);
        //rightFront.setDirection(DcMotorEx.Direction.REVERSE);
        rightBack.setDirection(DcMotorEx.Direction.REVERSE);


        // Sets all the wheel motors to stop moving immediately instead of gently slowing down when the power is 0
        leftFront.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        leftBack.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        rightBack.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);

        //[Add Comment Here]
        leftFront.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        leftBack.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        rightFront.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        rightBack.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);

        telemetry.addLine("Drivetrain Initialized!");
    }
}
