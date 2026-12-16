package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeArm extends SubsystemBase {
    private TalonFX armMotor;
    // private RelativeEncoder armMotorEncoder;

    private final double STOWED_ANGLE = 0, EXTENDED_ANGLE = 90;
    private final double ARMMOTOR_OUTPUT_MAGNITUDE = 0.25;
    private final double ANGLE_TOLERANCE = 2;

    public double getCurrentAngle() {
        return armMotor.getPosition().getValueAsDouble() * 360;
    }

    public void setTarget(double targetAngle) {
        while (! atTarget(targetAngle)) {
            double currentAngle = getCurrentAngle();
            if (currentAngle < targetAngle) {
                armMotor.setPosition(currentAngle + ARMMOTOR_OUTPUT_MAGNITUDE);
            } else if (currentAngle > targetAngle) {
                armMotor.setPosition(currentAngle - ARMMOTOR_OUTPUT_MAGNITUDE);
            }
        }
    }

    public boolean atTarget(double targetAngle) {
        double currentAngle = getCurrentAngle();
        if (Math.abs(targetAngle - currentAngle) <= ANGLE_TOLERANCE) {
            return true;
        }
        return false;
    }

    public IntakeArm() {
        armMotor = new TalonFX(1);
        armMotor.setPosition(0);
    }

    @Override
    public void periodic() {

    }
}