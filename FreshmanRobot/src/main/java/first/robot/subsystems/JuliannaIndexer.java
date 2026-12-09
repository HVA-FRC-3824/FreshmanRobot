package first.robot.subsystems;

import static org.wpilib.units.Units.Rotations;
import static org.wpilib.units.Units.RotationsPerSecond;
import static org.wpilib.units.Units.Volts;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.units.measure.Angle;
import org.wpilib.units.measure.AngularVelocity;
import org.wpilib.units.measure.Voltage;

// 1. Go to the team Onshape (talk to me if you don't have access),
//    and find our 2026 REV 1 robot. The mechanism you are going to be
//    programming is the circle in the bottom center of the robot.
//    It's function is to spin in one direction to move gamepieces (fuel)
//    into what we call the "dinosaur neck" which is another transfer
//    system that brings fuel to the turret.
public class JuliannaIndexer extends Mechanism {
    
    // 2. Create your variables/resources

    // Create a TalonFX motor object and create a Velocity Voltage motor request
    // https://v6.docs.ctr-electronics.com/en/stable/docs/api-reference/device-specific/talonfx/open-loop-requests.html

    // Create status signal variables for velocity, position, and voltage
    // https://v6.docs.ctr-electronics.com/en/stable/docs/api-reference/api-usage/status-signals.html
    // You do have to name these types explicity, i.e.: "StatusSignal<AngularVelocity>", "StatusSignal<Angle>".

    // 3. Create a function to configure the motors
    // https://v6.docs.ctr-electronics.com/en/stable/docs/api-reference/api-usage/configuration.html
    private void configureMotors() {

        
    }

    // 4. Initialize your variables and call the configureMotors() function.
    public JuliannaIndexer(int spindexerId) {

    }

    // 5. Find a way to get information from the motors
    // https://v6.docs.ctr-electronics.com/en/stable/docs/api-reference/api-usage/status-signals.html
    
    // Create a function that gets the velocity from the motor
    public AngularVelocity getVelocity() {
        return RotationsPerSecond.of(0.0);
    }

    // Create a function that gets the position from the motor
    public Angle getPosition() {
        return Rotations.of(0.0);
    }

    // Create a function that gets the velocity from the motor
    public Voltage getVoltage() {
        return Volts.of(0.0);
    }

    // 6. Create a command to set the desired velocity to 0
    // https://v6.docs.ctr-electronics.com/en/stable/docs/api-reference/api-usage/control-requests.html
    public Command stop() {
        return run(_ -> {}).named("Replace this with something descript!");
    }

    // 7. Create a command to set the desired velocity to Constants.SPINDEXER_SPEED
    //    hint: m_velocityVoltageRequest.withVelocity(Constants.SPINDEXER_SPEED)
    public Command index() {
        return run(_ -> {}).named("Replace this with something descript!");
    }
}
