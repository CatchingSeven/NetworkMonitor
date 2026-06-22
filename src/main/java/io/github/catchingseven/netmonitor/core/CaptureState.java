package io.github.catchingseven.netmonitor.core;
import io.github.catchingseven.netmonitor.model.PacketModel;

import java.util.List;
import java.util.Map;

public class CaptureState {
    private int currentVelocity; //Tracl total packets caught in current tick
    private Map <String, Integer> ipFrequencies; // Tracks how many times IP was seen in current tick
    private  List<PacketModel> recentPackets;



    public void logPacket(PacketModel packet){


    }

    public void resetState(){

    }

    public int getCurrentVelocity(){
        return currentVelocity;
    }

    public Map<String, Integer> getIpFrequencies(){
        return ipFrequencies;
    }

    public List<PacketModel> getRecentPackets(){
        return recentPackets;
    }
}
