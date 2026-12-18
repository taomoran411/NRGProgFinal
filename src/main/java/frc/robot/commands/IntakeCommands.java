package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.IntakeArm;
import frc.robot.subsystems.IntakeRollers;

public class IntakeCommands {
    public static Command extend(IntakeArm arm) {
        return Commands.runEnd(
            () -> arm.setTarget(arm.EXTENDED_ANGLE),
            () -> arm.stop(),
            arm
        ).until(() -> arm.atTarget(arm.EXTENDED_ANGLE));
    }

    public static Command stow(IntakeArm arm) {
        return Commands.runEnd(
            () -> arm.setTarget(arm.STOWED_ANGLE),
            () -> arm.stop(),
            arm
        ).until(() -> arm.atTarget(arm.STOWED_ANGLE));
    }

    public static Command rollIn(IntakeRollers rollers) {
        return Commands.runEnd(
            () -> rollers.intake(),
            () -> rollers.stop(),
            rollers
        );
    }

    public static Command outtake(IntakeRollers rollers) {
        return Commands.runEnd(
            () -> rollers.outtake(),
            () -> rollers.stop(),
            rollers
        );
    }
}