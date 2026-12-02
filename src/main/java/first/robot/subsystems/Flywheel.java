// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.subsystems;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import first.robot.constants.CAN;
import org.wpilib.command2.SubsystemBase;

public class Flywheel extends SubsystemBase {
  /// leader
  private final TalonFX m_motor1 = new TalonFX(CAN.kShooterRollerMotor1, CAN.S4);
  private final TalonFX m_motor2 = new TalonFX(CAN.kShooterRollerMotor2, CAN.S4);
  private final TalonFX m_motor3 = new TalonFX(CAN.kShooterRollerMotor3, CAN.S4);
  private final TalonFX m_motor4 = new TalonFX(CAN.kShooterRollerMotor4, CAN.S4);

  /** Creates a new Flywheel. */
  public Flywheel() {
    m_motor2.setControl(new Follower(m_motor1.getDeviceID(), MotorAlignmentValue.Aligned));
    m_motor3.setControl(new Follower(m_motor1.getDeviceID(), MotorAlignmentValue.Opposed));
    m_motor4.setControl(new Follower(m_motor1.getDeviceID(), MotorAlignmentValue.Opposed));

    TalonFXConfiguration config = new TalonFXConfiguration();

  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
