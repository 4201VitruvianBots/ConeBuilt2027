// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.subsystems;

import org.wpilib.command2.Command;
import org.wpilib.command2.SubsystemBase;
import org.wpilib.epilogue.Logged;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import first.robot.constants.CAN;
import first.robot.constants.INTAKE.ROLLERS;
import first.robot.constants.INTAKE.ROLLERS.INTAKE_SPEED;
import first.team4201.lib.utils.CtreUtils;

public class Intake extends SubsystemBase {
  @Logged(name = "Intake Motor 1", importance=Logged.Importance.DEBUG)
  private final TalonFX m_motor1 = new TalonFX(CAN.kIntakeRollerMotor1, CAN.S1);
  @Logged(name = "Intake Motor 2", importance=Logged.Importance.DEBUG)
  private final TalonFX m_motor2 = new TalonFX(CAN.kIntakeRollerMotor2, CAN.S3);



  /** Creates a new Intake. */
  public Intake() {
    TalonFXConfiguration config = new TalonFXConfiguration();
    config.Slot0.kP = ROLLERS.kP;
    config.Slot0.kD = ROLLERS.kD;

    config.Feedback.RotorToSensorRatio = ROLLERS.kGearRatio;
    config.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
    config.MotorOutput.NeutralMode = NeutralModeValue.Coast; // coast because like why not


    config.CurrentLimits.StatorCurrentLimit = ROLLERS.kStatorCurrentLimit;
    config.CurrentLimits.StatorCurrentLimitEnable = true;

    CtreUtils.configureTalonFx(m_motor1, config);
    CtreUtils.configureTalonFx(m_motor2, config);

    m_motor2.setControl(new Follower(m_motor1.getDeviceID(),MotorAlignmentValue.Opposed));

  }

  public void setSpeed(double speed) {
    m_motor1.setThrottle(speed);
  }

  public double getSpeed() {
    return m_motor1.getThrottle();
  }


  public boolean[] isConnected() {
    return new boolean[] {m_motor1.isConnected(), m_motor2.isConnected()};
  }

  public Command set(INTAKE_SPEED speed) {
    return this.runEnd(() -> setSpeed(speed.getValue()),() -> setSpeed(INTAKE_SPEED.IDLE.getValue()));
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
