package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;


@TeleOp(name = "SamanthaTeleOp", group = "TeleOp")
public class ExampleTeleOp extends LinearOpMode {

    @Override
    public void runOpMode() {
        // Get and initialize motors
        DcMotor motor = hardwareMap.get(DcMotor.class, "motor");

        // Wait for "Start" to be pressed on the driver station
        waitForStart();

        // This is the main "loop" of the teleop and what runs every "loop"
        while (opModeIsActive()) {
            // If x is pressed, turn on the motor
            if (gamepad1.xWasPressed()) {
                motor.setPower(1);
            }
            // If y is pressed, run the motor in reverse
            if (gamepad1.yWasPressed()) {
                motor.setPower(-1);
            }
            // If a is pressed, stop the motor
            if (gamepad1.aWasPressed()) {
                motor.setPower(0);
            }

            // If you want to show text, you can do that too
            telemetry.addLine("hello world");
            telemetry.update();
        }
    }
}
