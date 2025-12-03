package frc.robot.subsystems;

import edu.wpi.first.units.measure.Angle;
import edu.wpi.first.wpilibj.xrp.XRPServo;

public class ArmIOXRP implements ArmIO{

    private final XRPServo armServo = new XRPServo(4);

    @Override
    public void updateInputs(ArmIOInputs inputs){

        inputs.angleDegrees = armServo.getAngle();
        inputs.position = armServo.getPosition();
    }

    @Override
    public void setAngle(Angle angle){
        armServo.setAngle(angle.in(Degrees));
    }

    @Override
    public void setPosition(double position){
        armServo.setPosition(position);
    }


    
}
