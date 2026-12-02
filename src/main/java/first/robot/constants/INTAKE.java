package first.robot.constants;

import static org.wpilib.units.Units.Degrees;

import org.wpilib.math.system.DCMotor;
import org.wpilib.units.measure.Angle;

public class INTAKE {

  public class ROLLERS {}

  
    public class PIVOT {
        public static final double kP = 5.0; //TODO: Tune all of these
        public static final double kI = 1.0;
        public static final double kD = 1.0;
        public static final double kS = 1.0;
        public static final double kV = 1.0;
        public static final double kA = 1.0;
        public static final double kG = 1.0;
        
        public static final double kMotionMagicVelocity = 0.0;
        public static final double kMotionMagicAcceleration = 0.0;
        public static final double kMotionMagicJerk = 0.0;

        public static final double kStatorCurrentLimit = 65;

        public static final DCMotor pivotGearBox = DCMotor.getKrakenX44Foc(1);
        public static final double kGearRatio = 43.2 / 1.0;

        public static final Angle kMinAngle = Degrees.of(0.0);
        public static final Angle kMaxAngle = Degrees.of(180.0);

        public enum PIVOT_SETPOINT {
            STOWED(Degrees.of(0.0)),
            INTAKING(Degrees.of(126.53)); 

            private final Angle angle;

            PIVOT_SETPOINT(final Angle angle) {
                this.angle = angle;
            }

            public Angle getAngle() {
                return angle;
            }
        }
    }
    
}
