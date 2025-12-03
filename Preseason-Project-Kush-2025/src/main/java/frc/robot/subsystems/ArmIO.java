package frc.robot.subsystems;

import edu.wpi.first.units.measure.Angle;

public interface ArmIO {
    
    /*
     * The inputs class for a subsystem usually contains the stator and supply current,
     * temperature, voltage (or current), and also position, and/or velocity
     * 
     * In a typical subsystem we will have a boolean value called 'connected' that denotes whether
     * or not the device is reachable. In the IO class we are writing an interface, and we have to write out the type
     * of each variable. Ex: motorTemperatureCelsius, this tells us that the variable will retrive a value in degrees
     * celsius
     * 
     */

     @Autolog
     public static class ArmIOInputs{

        boolean connected = false;

        double angleDegrees = 0.0;

        double position = 0.0;

     }

     // In the IOInputs interface, we can write setter methods that will act on the motor(s)

     public default void updateInputs(ArmIOInputs inputs){};

     public default void setAngle(Angle angle){};

     public default void setPosition(double position){};

    
}
