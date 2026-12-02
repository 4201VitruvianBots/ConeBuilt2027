package first.team4201.lib.wpilib;

import first.robot.subsystems.Controls;

public interface AllianceInterface {
  static boolean isBlue() {
    return Controls.isBlueAlliance();
  }
}
