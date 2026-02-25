package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

public class Drivetrain {
    
    public static void init(){
        SparkMax right_front_drive = new SparkMax(1, MotorType.kBrushless);
        SparkMax right_back_drive = new SparkMax(2, MotorType.kBrushless);
        SparkMax left_front_drive = new SparkMax(1, MotorType.kBrushless);
        SparkMax left_back_drive = new SparkMax(1, MotorType.kBrushless);

    }
    
    public void setPower(double Power){

    }
}
