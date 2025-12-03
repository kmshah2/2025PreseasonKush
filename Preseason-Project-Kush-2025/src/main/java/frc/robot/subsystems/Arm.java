package frc.robot.subsystems;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

/*
 * This is the main subsystem file for the arm subsystem
 * 
 * All subsystems receive a reference to their IO implementation when constructed
 */
public class Arm extends SubsystemBase {

    private ArmIO armIO;

    // all subsystems create the AutoLogged version of their io inputs class

    private final ArmIOInputsAutoLogged inputs = new ArmIOInputsAutoLogged();

    @Override
    public void periodic(){

        // the first step iin periodic is to update the inputs from the IO implementation
        armIO.updateInputs(inputs);
    }

    public void setAngle(Angle angle){
        armIO.setAngle(angle);
    }

    public void setPosition(double position){
        armIO.setPosition(position);
    }

    // write two getter methods, they should get the value of the angle and position

    public double getAngle(){
        return inputs.angleDegrees;
    }

    public double getPosition(){
        return inputs.position;

        
    }

    








}
