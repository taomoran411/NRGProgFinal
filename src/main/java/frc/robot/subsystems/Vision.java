package frc.robot.subsystems;

import org.photonvision.PhotonCamera;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Vision extends SubsystemBase {
    private PhotonCamera camera;

    private final double CAM_HEIGHT, TAG_HEIGHT;

    public boolean hasTarget() {
        var result = camera.getLatestResult();
        return result.hasTargets();
    }

    public double getPitch() {
        return hasTarget() ? camera.getLatestResult().getBestTarget().getPitch() : 0;
    }

    public double getAprialTagID() {
        return hasTarget() ? camera.getLatestResult().getBestTarget().getFiducialId() : 0;
    }

    public double getHorizontalDistance() {
        return (TAG_HEIGHT - CAM_HEIGHT) / Math.tan(Math.toRadians(getPitch()));
    }

    public Vision() {
        camera = new PhotonCamera("ShooterCamera");
        CAM_HEIGHT = 0.5; // meters (fake value)
        TAG_HEIGHT = 0.5; // meters (fake value)
    }

    @Override
    public void periodic() {

    }
}