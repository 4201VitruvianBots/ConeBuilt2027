// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.subsystems;

import org.wpilib.command2.Command;
import org.wpilib.command2.SubsystemBase;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;

import first.robot.constants.CAN;
import first.robot.constants.INDEXER;
import first.robot.constants.INDEXER.INDEXER_SPEED;
import first.team4201.lib.utils.CtreUtils;

public class Indexer extends SubsystemBase {
  private final TalonFX m_motor1 = new TalonFX(CAN.kIndexerMotor1, CAN.S1);
  private final TalonFX m_motor2 = new TalonFX(CAN.kIndexerMotor2, CAN.S1);

  private final TalonFX m_motor3 = new TalonFX(CAN.kIndexerMotor3, CAN.S3);
  private final TalonFX m_motor4 = new TalonFX(CAN.kIndexerMotor4, CAN.S3);



  /** Creates a new Indexer. */
  public Indexer() {
    TalonFXConfiguration config = new TalonFXConfiguration();
    config.Slot0.kP = INDEXER.kP;
    config.Slot0.kD = INDEXER.kD;

    config.Feedback.RotorToSensorRatio = INDEXER.kGearRatio;
    config.CurrentLimits.StatorCurrentLimit = INDEXER.kStatorCurrentLimit;
    config.CurrentLimits.StatorCurrentLimitEnable = true;

    CtreUtils.configureTalonFx(m_motor1, config);
    CtreUtils.configureTalonFx(m_motor2, config);
    CtreUtils.configureTalonFx(m_motor3, config);
    CtreUtils.configureTalonFx(m_motor4, config);

    m_motor2.setControl(new Follower(m_motor1.getDeviceID(), MotorAlignmentValue.Aligned));
    m_motor3.setControl(new Follower(m_motor1.getDeviceID(), MotorAlignmentValue.Opposed));
    m_motor4.setControl(new Follower(m_motor1.getDeviceID(), MotorAlignmentValue.Opposed));
  }

  public void setSpeed(double speed) {
    m_motor1.setThrottle(speed);
  }

  public double getSpeed() {
    return m_motor1.getThrottle();
  }

  public boolean[] isConnected() {
    return new boolean[] {m_motor1.isConnected(), m_motor2.isConnected(), m_motor3.isConnected(), m_motor4.isConnected()};
  }

  public Command set(INDEXER_SPEED speed) {
    return this.runEnd(() -> setSpeed(speed.getValue()), ()-> setSpeed(INDEXER_SPEED.IDLE.getValue()));
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
