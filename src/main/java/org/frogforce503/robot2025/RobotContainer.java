package org.frogforce503.robot2025;

import org.frogforce503.lib.util.DoublePressTracker;
import org.frogforce503.lib.util.ErrorUtil;
import org.frogforce503.lib.util.TriggerUtil;
import org.frogforce503.test.UnitTest;

import lombok.experimental.ExtensionMethod;

@ExtensionMethod({DoublePressTracker.class, TriggerUtil.class})
public class RobotContainer implements UnitTest {
    // Subsystems
    // private final Elevator elevator;
    
    public RobotContainer() {
        // Initialize subsystems based on robot type
        switch (Constants.getRobot()) {
            case CompBot -> {
                
            }
            case PracticeBot -> {
                
            }
            case SimBot -> {
                
            }
            case ProgrammingBot -> {
                
            }
            default -> {
                System.err.println("What happened here?" + ErrorUtil.attachJavaClassName(RobotContainer.class));
            }
        }

        // elevator.setDefaultCommand(new TuneElevator(elevator));

        configureButtonBindings();
    }

    private void configureButtonBindings() {
        
    }

    public void robotPeriodic() {
        
    }

    public void autonomousInit() {
        
    }

    public void teleopInit() {
        
    }

    public void disabledInit() {
        
    }

    public void disabledPeriodic() {
        
    }

    @Override
    public void test() {

    }
}