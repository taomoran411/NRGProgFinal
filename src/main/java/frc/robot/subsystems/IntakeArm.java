package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeArm extends SubsystemBase {
    private TalonFX armMotor;
    // private RelativeEncoder armMotorEncoder;

    public final double STOWED_ANGLE = 0, EXTENDED_ANGLE = 90;
    private final double ARMMOTOR_OUTPUT_MAGNITUDE = 0.25;
    private final double ANGLE_TOLERANCE = 2;

    public double getCurrentAngle() {
        return armMotor.getPosition().getValueAsDouble() * 360;
    }

    public boolean atTarget(double targetAngle) {
        double currentAngle = getCurrentAngle();
        return Math.abs(targetAngle - currentAngle) <= ANGLE_TOLERANCE;
    }

    public void setTarget(double targetAngle) {
        if (atTarget(targetAngle)) {
            armMotor.set(0);
        } else if (getCurrentAngle() < targetAngle) {
            armMotor.set(ARMMOTOR_OUTPUT_MAGNITUDE);
        } else {
            armMotor.set(-ARMMOTOR_OUTPUT_MAGNITUDE);
        }
    }

    public void stop() {
        armMotor.set(0);
    }

    public IntakeArm() {
        armMotor = new TalonFX(1);
        armMotor.setPosition(0);
    }

    @Override
    public void periodic() {

    }
}