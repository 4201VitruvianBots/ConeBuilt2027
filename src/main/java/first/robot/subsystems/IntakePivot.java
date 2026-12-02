// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.subsystems;

import static org.wpilib.units.Units.Degrees;
import static org.wpilib.units.Units.Radians;
import static org.wpilib.units.Units.Rotations;

import org.opencv.features2d.FlannBasedMatcher;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.MotionMagicTorqueCurrentFOC;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.FeedbackSensorSourceValue;
import com.ctre.phoenix6.signals.GravityTypeValue;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

import first.robot.constants.CAN;
import first.robot.constants.INTAKE.PIVOT;
import first.robot.constants.INTAKE.PIVOT.PIVOT_SETPOINT;
import first.team4201.lib.utils.CtreUtils;

import org.wpilib.command2.Command;
import org.wpilib.command2.RunCommand;
import org.wpilib.command2.SubsystemBase;
import org.wpilib.epilogue.Logged;
import org.wpilib.units.measure.Angle;

public class IntakePivot extends SubsystemBase {

  @Logged(name = "Intake Pivot", importance = Logged.Importance.DEBUG)
  private final TalonFX m_motor = new TalonFX(CAN.kIntakePivotMotor, CAN.S3);

  private final MotionMagicTorqueCurrentFOC m_request = new MotionMagicTorqueCurrentFOC(Rotations.of(0.0));

  private Angle m_desiredAngle = PIVOT_SETPOINT.STOWED.getAngle();

  

  /** Creates a new IntakePivot. */
  public IntakePivot() {
    
    TalonFXConfiguration config = new TalonFXConfiguration();
    config.Slot0.kP = PIVOT.kP;
    config.Slot0.kI = PIVOT.kI;
    config.Slot0.kD = PIVOT.kD;
    config.Slot0.kS = PIVOT.kS;
    config.Slot0.kA = PIVOT.kA;
    config.Slot0.kG = PIVOT.kG;

    config.Feedback.FeedbackSensorSource = FeedbackSensorSourceValue.RotorSensor;
    config.Feedback.SensorToMechanismRatio = PIVOT.kGearRatio;

    config.Slot0.GravityType = GravityTypeValue.Arm_Cosine;
    config.MotorOutput.NeutralMode = NeutralModeValue.Brake;
    config.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
    config.ClosedLoopGeneral.ContinuousWrap = false;

    config.MotionMagic.MotionMagicAcceleration = PIVOT.kMotionMagicAcceleration;
    config.MotionMagic.MotionMagicCruiseVelocity = PIVOT.kMotionMagicVelocity;
    config.MotionMagic.MotionMagicJerk = PIVOT.kMotionMagicJerk;

    config.CurrentLimits.StatorCurrentLimit = PIVOT.kStatorCurrentLimit;
    config.CurrentLimits.StatorCurrentLimitEnable = true;

    CtreUtils.configureTalonFx(m_motor, config);
    m_motor.setPosition(0);
  }

  public void setPosition(Angle radians) {
    m_desiredAngle = Degrees.of(Math.clamp(radians.in(Radians), PIVOT.kMinAngle.in(Radians), PIVOT.kMaxAngle.in(Radians)));
    m_motor.setControl(m_request.withPosition(m_desiredAngle.in(Rotations)));
  }

  // TODO: don't use this II
  public void setPercentOut(double speed) {
    m_motor.setThrottle(speed);
  }

  public Angle getAngle() {
    return m_motor.getPosition(true).getValue();
  }

  public double getAngleButNotRadiansSoItsWorse() {
    return getAngle().in(Degrees);
  }

  @Logged(name="Connection Status", importance=Logged.Importance.DEBUG)
  public boolean isConnected() {
    return m_motor.isConnected();
  }

  ///set intake to point (in **radians** because they are superior)
  public Command command(PIVOT_SETPOINT setpoint) {
    return this.runOnce(() -> setPosition(setpoint.getAngle()));
  }

  public Command sendPivotDown() {
    return this.startEnd(() -> new RunCommand(() -> setPercentOut(0.5), this).withTimeout(2.0), () -> m_motor.setPosition(PIVOT_SETPOINT.INTAKING.getAngle().in(Rotations)));
  }


  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
