package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;


@TeleOp(name = "UGHHHHHTeleOp", group = "TeleOp")
public class GraceExampleTeleOp extends LinearOpMode {
    private Servo myServo;
    @Override
    public void runOpMode() {
        // Get and initialize motors
        // motor = Right front motor 2 = left front motor 3 = right back motor 4 = left back
        DcMotor motor = hardwareMap.get(DcMotor.class, "motor");
        DcMotor motor2 = hardwareMap.get(DcMotor.class, "motor2");
        DcMotor motor3 = hardwareMap.get(DcMotor.class, "motor3");
        DcMotor motor4 = hardwareMap.get(DcMotor.class, "motor4");
        DcMotor spinForever = hardwareMap.get(DcMotor.class, "spinForever");
         myServo = hardwareMap.get(Servo.class, "myServo");
         // positional servo
    // motor4 is moving backwards and motor2 is moving slowly when making the drive go forward





        boolean shouldStopOrStart = false;
        boolean motorStopOrStart = false;

        motor2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        motor2.setDirection(DcMotorSimple.Direction.REVERSE);
        motor4.setDirection(DcMotorSimple.Direction.REVERSE);
        // Wait for "Start" to be pressed on the driver station
        waitForStart();

        // This is the main "loop" of the teleop and what runs every "loop"
        while (opModeIsActive()) {

            double forward = -gamepad1.left_stick_y;
            double strafe = gamepad1.left_stick_x;
            double turn = gamepad1.right_stick_x;

            double frontLeftPower = forward + strafe + turn;
            double backLeftPower = forward-strafe+turn;
            double frontRightPower = forward - strafe - turn;
            double backRightPower = forward+ strafe - turn;

            double max = Math.max(Math.abs(frontLeftPower), Math.abs(backLeftPower));
            max = Math.max(max, Math.abs(frontRightPower));
            max = Math.max(max, Math.abs(backRightPower));

            telemetry.addData("max: ", max);
            telemetry.addData("FLP: ", frontLeftPower);
            telemetry.addData("BLP: ", backLeftPower);
            telemetry.addData("FRP: ", frontRightPower);
            telemetry.addData("BRP: ", backRightPower);
            if(max > 1.0) {
                frontLeftPower/=max;
                backLeftPower /= max;
                backRightPower /= max;
                frontRightPower /= max;
            }
            //send power to mo motors
            motor2.setPower(frontLeftPower);
            motor4.setPower(backLeftPower);
            motor.setPower(frontRightPower);
            motor3.setPower(backRightPower);

            spinForever.setPower(1);

//            // If x is pressed, turn on the motor
//            if (gamepad1.xWasPressed()) {
//                motor.setPower(1);
//            }
            // If y is pressed, run the motor in reverse
//            if (gamepad1.yWasPressed()) {
//                motor.setPower(-1);
//            }
            // If a is pressed, stop the motor
//            if (gamepad1.aWasPressed()) {
//                motor.setPower(0);
//                // motor2.setPower(0.5);
//            }
            if(gamepad1.yWasPressed()){
                motorStopOrStart = !motorStopOrStart;
            }

            if (gamepad1.bWasPressed()){
                shouldStopOrStart = !shouldStopOrStart;
            }

            if (shouldStopOrStart) {
                motor2.setPower(1);
            } else {
                motor2.setPower(0);
            }
            if (motorStopOrStart) {
                motor.setPower(1);
            } else {
                motor.setPower(0);
            }

            if(gamepad1.a){
                myServo.setPosition(1); // max position
            }
            if(gamepad1.b){
                myServo.setPosition(0.5); // middle position
            }
            if(gamepad1.y){
                myServo.setPosition(0); // min position
            }

            telemetry.addData("Servo Position", myServo.getPosition());
            telemetry.update();

            // If you want to show text, you can do that too
            telemetry.addLine("hiiiiiiiiiiiii");
            telemetry.update();
            telemetry.addData("FL (REAL) Power", motor2.getPower());

        }
    }
}
