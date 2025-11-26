package org.frogforce503.robot2025.subsystems.elevator;

import org.frogforce503.lib.subsystem.FFSubsystemBase;
import org.frogforce503.lib.util.LoggedTracer;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.ElevatorFeedforward;
import edu.wpi.first.math.trajectory.TrapezoidProfile.Constraints;
import lombok.Setter;

public class Elevator extends FFSubsystemBase {
    @Setter private ElevatorFeedforward feedforward = ElevatorConstants.kFF.getElevatorFF();
    @Setter private Constraints constraints = ElevatorConstants.kConstraints;

    public Elevator() {}

    @Override
    public void periodic() {
        super.periodic();

        // Record cycle time
        LoggedTracer.record("Elevator");
    }

    public double getHeight() {
        return 0.0;
    }

    public void setPID(double kP, double kI, double kD) {
        
    }

    @Override
    public void setBrakeMode(boolean enabled) {
        
    }

    @Override
    public void stop() {
        
    }

    public void runOpenLoop(double output) {
        
    }

    public void setHeight(double height) {
        
    }

    public boolean isAtHeight(double setpointHeight, double tolerance) {
        return MathUtil.isNear(setpointHeight, getHeight(), tolerance);
    }
}