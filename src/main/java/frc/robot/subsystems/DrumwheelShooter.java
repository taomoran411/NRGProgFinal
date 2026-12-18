package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class DrumwheelShooter extends SubsystemBase {
    private TalonFX drumwheelMotor;
    private PIDController drumwheelPIDController = new PIDController(0.0005, 0, 0);

    public double getVelocity() {
        return drumwheelMotor.getVelocity().getValueAsDouble() * 60;
    }

    public void stop() {
        drumwheelMotor.set(0);
        drumwheelPIDController.reset();
    }

    public void setVelocity(double targetVelocity) {
        if (targetVelocity == 0) { stop(); }
        
        drumwheelPIDController.setSetpoint(targetVelocity);
        double output = MathUtil.clamp(drumwheelPIDController.calculate(getVelocity(), drumwheelPIDController.getSetpoint()), 0, 1);
        drumwheelMotor.set(output);
    }

    public double distance2RPM(double distance) {
        return (distance >= 1 && distance <= 5) ? 1500 + 500 * distance : 0;
    }


    public void atTargetVelocity() {
        drumwheelPIDController.setTolerance(100);
        if (drumwheelPIDController.atSetpoint()) {
            stop();
        }
    }

    public DrumwheelShooter() {
        drumwheelMotor = new TalonFX(3);
    }

    @Override
    public void periodic() {

    }
}