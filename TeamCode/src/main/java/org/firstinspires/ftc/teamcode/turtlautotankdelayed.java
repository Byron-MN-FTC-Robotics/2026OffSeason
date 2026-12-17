/* Copyright (c) 2017 FIRST. All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without modification,
 * are permitted (subject to the limitations in the disclaimer below) provided that
 * the following conditions are met:
 *
 * Redistributions of source code must retain the above copyright notice, this list
 * of conditions and the following disclaimer.
 *
 * Redistributions in binary form must reproduce the above copyright notice, this
 * list of conditions and the following disclaimer in the documentation and/or
 * other materials provided with the distribution.
 *
 * Neither the name of FIRST nor the names of its contributors may be used to endorse or
 * promote products derived from this software without specific prior written permission.
 *
 * NO EXPRESS OR IMPLIED LICENSES TO ANY PARTY'S PATENT RIGHTS ARE GRANTED BY THIS
 * LICENSE. THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS
 * "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO,
 * THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE
 * FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
 * DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
 * SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
 * CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
 * OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
 * OF THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
 */

package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.ElapsedTime;

/*
 * This OpMode executes a Tank Drive control TeleOp a direct drive robot
 * The code is structured as an Iterative OpMode
 *
 * In this mode, the left and right joysticks control the left and right motors respectively.
 * Pushing a joystick forward will make the attached motor drive forward.
 * It raises and lowers the claw using the Gamepad Y and A buttons respectively.
 * It also opens and closes the claws slowly using the left and right Bumper buttons.

 * Use Android Studio to Copy this Class, and Paste it into your team's code folder with a new name.
 * Remove or comment out the @Disabled line to add this OpMode to the Driver Station OpMode list
 */

@Autonomous(name="Tortl-hakkor-tank-auto-shoot-delay", group="Robot")
// @Disabled
public class turtlautotankdelayed extends OpMode {

    /* Declare OpMode members. */
    public DcMotor leftDrive = null;
    public DcMotorEx Shooter = null;
    public DcMotor Feeder = null;
    public DcMotor rightDrive = null;
    public DcMotor topClaw = null;
    public CRServo leftClaw = null;
    public CRServo rightClaw = null;
    // determine timers
    private final ElapsedTime timer = new ElapsedTime();
    private final ElapsedTime timetimer = new ElapsedTime();
    //define variables
 static int time = 15;
    /*
     * Code to run ONCE when the driver hits INIT
     *

     */
    @Override
    public void init() {

        // Define and Initialize Motors
        leftDrive = hardwareMap.get(DcMotor.class, "left_drive");
        rightDrive = hardwareMap.get(DcMotor.class, "right_drive");
        topClaw = hardwareMap.get(DcMotor.class, "top_claw");
        leftClaw = hardwareMap.get(CRServo.class, "left_claw");
        rightClaw = hardwareMap.get(CRServo.class, "right_claw");
        Feeder = hardwareMap.get(DcMotor.class, "Feeder");
        Shooter = hardwareMap.get(DcMotorEx.class, "Shooter");

        // To drive forward, most robots need the motor on one side to be reversed, because the axles point in opposite directions.
        // Pushing the left and right sticks forward MUST make robot go forward. So adjust these two lines based on your first test drive.
        // Note: The settings here assume direct drive on left and right wheels.  Gear Reduction or 90 Deg drives may require direction flips
        rightDrive.setDirection(DcMotor.Direction.REVERSE);
        topClaw.setDirection(DcMotor.Direction.FORWARD);
        leftClaw.setDirection(CRServo.Direction.REVERSE);
        rightClaw.setDirection(CRServo.Direction.FORWARD);


        // If there are encoders connected, switch to RUN_USING_ENCODER mode for greater accuracy
        leftDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightDrive.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        Shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        // Define and initialize ALL installed servos.
        int position = leftDrive.getCurrentPosition();
        // Send telemetry message to signify robot waiting;
        telemetry.addData(">", "Robot Ready.  Press START. NOW, I SAID PRESS START. DO ITTTTTTTTT");    //
    }


    /*
     * Code to run REPEATEDLY after the driver hits INIT, but before they hit START
     */
    @Override
    public void init_loop() {

    }

    /*
     * Code to run ONCE when the driver hits START
     *
     * Btw this is where annoying crap starts ;D
     */
    @Override
    public void start() {
        timer.reset();
        while (timer.seconds() < time-1); //ignore the warning.
        timetimer.reset();
        Shooter.setPower(globalvar.SHOOT_MAX_POWER_AUTO);
        Feeder.setPower(-0.8);
        topClaw.setPower(0.4);
        leftDrive.setPower(1);
        rightDrive.setPower(1);
        while (timetimer.seconds() < 1)
            leftDrive.setPower(0);
        rightDrive.setPower(0);
        while (timetimer.seconds() < 16) {
            double left;
            double right;
            // Run wheels in tank mode (note: The joystick goes negative when pushed forward, so negate it)
            left = 0;
            right = 0;
            if (false) {
                leftDrive.setPower(left);
                rightDrive.setPower(right);
            } else {
                leftDrive.setPower(0);
                rightDrive.setPower(0);
            }

            // Use triggers to run the good ol shooter! (right trigger shoot and right bumper to unshoot/unjam idk whatever ya wanna call it
            if (true) {
                if (globalvar.MIN_SHOOT_VELOCITY < Shooter.getVelocity()) {
                    Feeder.setPower(globalvar.FEED_POWER);
                } else {
                    Feeder.setPower(-globalvar.FEED_POWER);
                }
                if (globalvar.MAX_SHOOT_VELOCITY > Shooter.getVelocity()) {
                    Shooter.setPower(globalvar.SHOOT_MAX_POWER_AUTO);
                } else {
                    Shooter.setPower(0);
                }
            } else if (false) {
                Feeder.setPower(-globalvar.FEED_POWER);
                Shooter.setPower(globalvar.SHOOT_REVERSE_POWER);
                timer.reset();
            }
            else
            {
                Shooter.setPower(0.0);
                Feeder.setPower(0.0);
                timer.reset();
            }


            // Use gamepad buttons to move the arm up (Y) and down (A)
            if (false) {
                topClaw.setPower(globalvar.ARM_UP_POWER);
                leftClaw.setPower(globalvar.ARM_UP_POWER);
                rightClaw.setPower(globalvar.ARM_UP_POWER);
            } else if (false) {
                topClaw.setPower(globalvar.ARM_DOWN_POWER);
                leftClaw.setPower(globalvar.ARM_DOWN_POWER);
                rightClaw.setPower(globalvar.ARM_DOWN_POWER);
            }
            else
            {  topClaw.setPower(0.0);
                leftClaw.setPower(0.0);
                rightClaw.setPower(0.0);
            }

            // Send telemetry message to signify robot running;
            telemetry.addData("shoot-speed", "%.2f", Shooter.getVelocity());

        }

        //start drive to the thingy
        Shooter.setPower(0);
        Feeder.setPower(-0);
        topClaw.setPower(0);
//        while (timer.seconds() < 15) {
//            leftDrive.setPower(0.5);
//            rightDrive.setPower(-0.1);
//        }
//        leftDrive.setPower(0);
//        rightDrive.setPower(0);

    }

    @Override
    public void loop() {
        telemetry.clearAll();
        if (timer.seconds() >  2) {
            timer.reset();
        } else if (timer.seconds() > 1) {
            telemetry.addData(">", " YeSSIR");
            telemetry.addData(">", "(0");
            telemetry.addData(">", " |)");
            telemetry.addData(">", "/ )");
            telemetry.addData(">", " ya did it :3");
        } else if (timer.seconds() > 0) {
            telemetry.addData(">", " YeSSIR");
            telemetry.addData(">", " 0)");
            telemetry.addData(">", "(|");
            telemetry.addData(">", "( )");
            telemetry.addData(">", " ya did it :3");
        }
        telemetry.update();
        }







    @Override
    public void stop() {
        leftDrive.setPower(-0);
        rightDrive.setPower(-0);
       Feeder.setPower(-0);
       Shooter.setPower(-0);
    }

        /*
         * Code to run REPEATEDLY after the driver hits START but before they hit STOP
         */


    }
