package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.limelightvision.*;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.Telemetry;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import java.util.List;

//IF YOURE ON MAC AND NEED TO CONNECT TO WIFI...Surina! Then heres the wireless connection command
// "/Users/surina/Downloads/platform-tools/adb connect 192.168.43.1:5555"

public class LimeLight {
    private Limelight3A lime;

    //final private double Flength = 3.57;

    final private double VertHOffset = 240;

    final private double camHeight = 25.35 * 10;
    final private double pollenHeight  = 71.1/2; //milimeters :D yikade sus hahahahha lol
    final private double VertLOffset = 42;  //degrees

    final private double VerticalFocalLength = 465.988794977; //pixels
    final private double HorizontalFocalLength = 625.221375527; //pixels

    final private double Xdistance = (camHeight-pollenHeight)/ Math.tan(VertHOffset);





    //final private double theta = 2*Math.atan(VertHOffset*heightDif/VerticalFocalLength); // AKA 172.504435778
   // final private double camDistance = (VerticalFocalLength * heightDif)/VertHOffset;// calculates the horizontal distance from the camera to the

    private double px, py;
    private int pipe = 1;
    //pipe 0 = blue
    //pipe 1 = yellow
    //pipe 2 = red
    //pipe 3 = aprilTags

//    public Limelight(int pipeline){
//        pipe = pipeline;
//    }




    private HardwareMap hardwareMap;
    private Telemetry telemetry;

    public LimeLight(Telemetry telemetry) {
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

                double acualLength = camHeight-pollenHeight/Math.tan(Math.toRadians(46+ ty));

                telemetry.addData("acual leenth", acualLength);


                telemetry.addData("Pipline", pipe);
                telemetry.addData("Tx", "%.2f", tx);
                telemetry.addData("Ty", "%.2f", ty);
                telemetry.addData("Ta (size)", "%.2f", ta);


                px = ((Math.tan(Math.toRadians(tx))/Math.tan(Math.toRadians(54.5/2)))+1)*480/2;
                py = (1-(Math.tan(Math.toRadians(ty))/Math.tan(Math.toRadians(42/2))))*640/2;

                telemetry.addData("This is the px: ", "%.2f", px);
                telemetry.addData("This is the py: ", "%.2f", py);


                // postive x - camera is to the right

                final double originX = 320;
                final double originY = 240;

                // 3D Color Detection
                if(pipe == 1 ){ // True nectar size but in 2d (in inches squared):

                    double heightDif = Math.abs(camHeight - pollenHeight);

                    double camDistance = (VerticalFocalLength * heightDif)/ VertHOffset;

                    double horizontalOffset = px - originX;
                    double verticalOffset = py - originY;


                    double physicalX = (horizontalOffset * camDistance)/ HorizontalFocalLength;
                    double physicalY = camDistance;

                    double xInches = physicalX / 25.4;
                    double yInches = physicalY / 25.4;

                    telemetry.addData("Pixel X", "%.2f", px);
                    telemetry.addData("Pixel Y", "%.2f", py);

                    telemetry.addData("Distance (mm)", "%.2f", camDistance);
                    telemetry.addData("Distance (in)", "%.2f", camDistance / 25.4);

                    telemetry.addData("Height Difference (mm)",
                            "%.2f", heightDif);

                    telemetry.addData("Vertical Offset (px)",
                            "%.2f", verticalOffset);

                    telemetry.addData("Horizontal Offset (px)",
                            "%.2f", horizontalOffset);

                    telemetry.addData("Distance (mm)",
                            "%.2f", camDistance);

                    telemetry.addData("Distance (in)",
                            "%.2f", yInches);

                    telemetry.addData("Physical X (mm)",
                            "%.2f", physicalX);

                    telemetry.addData("Physical Y (mm)",
                            "%.2f", physicalY);

                    telemetry.addData("Physical X (in)",
                            "%.2f", xInches);

                    telemetry.addData("Physical Y (in)",
                            "%.2f", yInches);


                }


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

                        Position inches = position.toUnit(DistanceUnit.INCH);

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


