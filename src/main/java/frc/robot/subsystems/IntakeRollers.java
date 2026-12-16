package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeRollers extends SubsystemBase {
    private TalonFX rollerMotor;

    private final double INTAKE_OUTPUT = 0.75;
    private final double OUTTAKE_OUTPUT = -0.75;
    private final double STOP_OUTPUT = -0;

    public void move (double output) {
        rollerMotor.set(output);
    }

    public IntakeRollers() {
        rollerMotor = new TalonFX(2);
    }

    @Override
    public void periodic() {

    }
}