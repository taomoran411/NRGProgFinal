package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.DrumwheelShooter;
import frc.robot.subsystems.Vision;

public class ShooterCommands {
    public static Command shootForDistance(DrumwheelShooter shooter, Vision vision) {
//         While running, get the distance to the target using the function you made earlier, calculate the required RPM, and update the shooter controller.
        // If the target is lost or the distance is outside 1–5 m, stop the shooter. Resume when a valid distance returns.
        // Assume fuel is automatically fed when the shooter is at speed

        return Commands.runEnd(
            () -> {
                if (vision.hasTarget()) {
                    double distance = vision.getHorizontalDistance();
                    double targetRPM = shooter.distance2RPM(distance);
                    shooter.setVelocity(targetRPM);
                } else {
                    shooter.stop();
                }
            },
            () -> shooter.atTargetVelocity()
        );
    }
}
