package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

@TeleOp(name = "Motor Diagnostic Test", group = "Diagnostic")
public class MotorDiagnosticTest extends LinearOpMode {

    private DcMotor testMotor;

    @Override
    public void runOpMode() {
        // Make sure "test_motor" matches your Robot Configuration name
        testMotor = hardwareMap.get(DcMotor.class, "test_motor");

        // Reset encoder to 0 and let the shaft spin freely by hand
        testMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        testMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        testMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        telemetry.addLine("Ready! Mark the shaft, press PLAY, and spin 1 full turn.");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            // Press A on Gamepad 1 anytime to reset the count back to 0
            if (gamepad1.a) {
                testMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
                testMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            }

            int ticks = Math.abs(testMotor.getCurrentPosition());

            // Assumes standard 28 ticks/rev and 6000 RPM bare motor
            double estRatio = ticks / 28.0;
            double estRpm = (estRatio > 0) ? (6000.0 / estRatio) : 0;

            telemetry.addData("Raw Ticks", ticks);
            telemetry.addData("Est. Gear Ratio (after 1 turn)", "%.1f : 1", estRatio);
            telemetry.addData("Est. Max RPM (after 1 turn)", "%.0f RPM", estRpm);
            telemetry.addLine("\n[Press 'A' on Gamepad 1 to reset to 0]");
            telemetry.update();
        }
    }
}