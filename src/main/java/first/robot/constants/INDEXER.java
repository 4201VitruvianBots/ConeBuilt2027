package first.robot.constants;

import org.wpilib.math.system.DCMotor;

public class INDEXER {

    public static final double kP = 1.0; //these values hik dont matter
    public static final double kD = 1.0;

    public static final double kStatorCurrentLimit = 40;
    public static final double kGearRatio = 1.0;

    public static final DCMotor indexerGearBox = DCMotor.getKrakenX60Foc(4);

    public enum INDEXER_SPEED {
        IDLE(0.0),
        INDEXING(0.85),
        REVERSING(-0.2);

        private final double percentOut;

        INDEXER_SPEED(double percentOut) {
            this.percentOut = percentOut;
        }
        
        public double getValue() {
            return percentOut;
        }

    }
}