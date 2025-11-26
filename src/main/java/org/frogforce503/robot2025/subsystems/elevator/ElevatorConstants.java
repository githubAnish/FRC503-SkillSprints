package org.frogforce503.robot2025.subsystems.elevator;

import org.frogforce503.lib.motorcontrol.FFConfig;
import org.frogforce503.lib.motorcontrol.PIDConfig;

import edu.wpi.first.math.trajectory.TrapezoidProfile.Constraints;
import edu.wpi.first.math.util.Units;

/** Constants for FRC 503 Robot 2025 Elevator */
public final class ElevatorConstants {
    // Config
    public static final int id = 0;
    public static final double mechanismRatio = 5.90;
    public static final double sprocketPitchDiameter = Units.inchesToMeters(1.74); // multiply this by Math.PI to convert from rotations to meters, think of circle circumference
    
    public static final boolean inverted = false;
    public static final int statorCurrentLimit = 80;
    public static final double voltageCompensation = 12.0;

    public static final PIDConfig kPID = new PIDConfig(0.0, 0.0, 0.0);
    public static final FFConfig kFF = new FFConfig(0.0, 0.0, 0.0, 0.0);
    public static final Constraints kConstraints =
        new Constraints(
            Units.inchesToMeters(0), // max velocity in meters per second
            Units.inchesToMeters(0)  // max acceleration in meters per second squared
        );

    public static final double simCarriageMass = Units.lbsToKilograms(20.163);

    // Limits / Setpoints
    public static final double kTolerance = Units.inchesToMeters(0.5);
    public static final double kMinHeight = Units.inchesToMeters(0.0);
    public static final double kMaxHeight = Units.inchesToMeters(30.0);
}