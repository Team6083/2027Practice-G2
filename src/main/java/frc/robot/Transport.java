package frc.robot;

import com.ctre.phoenix.motorcontrol.VictorSPXControlMode;
import com.ctre.phoenix.motorcontrol.can.VictorSPX;

public class Transport {
    private VictorSPX TransportVictorSPX = new VictorSPX(36);

    public void setTransportState(boolean state) {
        if (state) {
            TransportVictorSPX.set(VictorSPXControlMode.PercentOutput, 0.5);
        } else {
            TransportVictorSPX.set(VictorSPXControlMode.PercentOutput, 0);
        }
    }

}