package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.limelightvision.*;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import java.util.List;

//IF YOURE ON MAC AND NEED TO CONNECT TO WIFI...Surina! Then heres the wireless connection command
// "/Users/surina/Downloads/platform-tools/adb connect 192.168.43.1:5555"

public class FunkyApril {
    private Limelight3A lime;
    private double px, py;
    private int pipe = 3;
    //pipe 0 = blue
    //pipe 1 = yellow
    //pipe 2 = red
    //pipe 3 = aprilTags

//    public Limelight(int pipeline){
//        pipe = pipeline;
//    }




    private HardwareMap hardwareMap;
    private Telemetry telemetry;

    public FunkyApril(Telemetry telemetry) {
        this.telemetry = telemetry;
    }

    public void init(HardwareMap hardwareMap) {
        this.hardwareMap = hardwareMap;
        lime = hardwareMap.get(Limelight3A.class, "lime");
        lime.setPollRateHz(30);
        lime.start();

        lime.pipelineSwitch(pipe);

        telemetry.addData("Pipeline", pipe);
        telemetry.addLine("LimeLight Ready");
        telemetry.update();
    }

    public void loop(){
        LLResult test = lime.getLatestResult();

        if (test != null && test.isValid()) {

            if (pipe == 1){
                telemetry.addLine("color detected");



                double tx = test.getTx();
                double ty = test.getTy();
                double ta = test.getTa();

                if(ty<0){
                    ty*=-1;
                }


                telemetry.addData("Pipline", pipe);
                telemetry.addData("Tx", "%.2f", tx);
                telemetry.addData("Ty", "%.2f", ty);
                telemetry.addData("Ta (size)", "%.2f", ta);



                // postive x - camera is to the right
                // postive y - camera is up


            }
            else if (pipe == 3) {

                List<LLResultTypes.FiducialResult> tags =
                        test.getFiducialResults();
                telemetry.addData("aprilTags Dectected", tags.size());
                telemetry.addData("pipeline", pipe);

                if (tags.isEmpty()) {
                    telemetry.addData("AprilTag", "No apriltag detected ");

                }

                for (int i = 0; i < tags.size(); i++) {

                    LLResultTypes.FiducialResult tag = tags.get(i);
                    telemetry.addLine(
                            "____________________");

                    telemetry.addData("tag" + i + " ID", tag.getFiducialId());

                    telemetry.addData("tag" + i + " X Degrees", "%.2f", tag.getTargetXDegrees());

                    telemetry.addData("tag" + i + "Y Degrees", "%.2f", tag.getTargetYDegrees());

                    telemetry.addData("tag" + i + "Area", "%.2f", tag.getTargetArea());

                    telemetry.addData("tag" + i + "Family", tag.getFamily());

                    Pose3D pose = tag.getTargetPoseCameraSpace();

                    if (pose == null ) {
                        telemetry.addLine("3d position in null");
                    }
                    else {

                        telemetry.addData("pose", pose);

                        Position position = pose.getPosition();

                        //Position inches = position.toUnit(DistanceUnit.INCH);

                        double cameraX = pose.getPosition().x;//inches.x;
                        double cameraY = pose.getPosition().y;//inches.y;
                        double cameraZ = pose.getPosition().z;//inches.z;

                        telemetry.addData("CameraX", "%.2f", cameraX);
                        telemetry.addData("CameraY", "%.2f", cameraY);
                        telemetry.addData("CameraZ", "%.2f", cameraZ);
                        telemetry.addData("\nPosition print: ", position);



                    }

                }

            }


        } else if (pipe == 3) {

            telemetry.addData("Apriltag", "No apriltag detected");

        } else {
            telemetry.addData("Limelight", "No target detected");

        }


        telemetry.update();

    }


    public void stop() {
        lime.stop();
    }



}


