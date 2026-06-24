package io.github.catchingseven.netmonitor.core;
import io.github.catchingseven.netmonitor.model.PacketModel;
import org.pcap4j.packet.IpV4Packet;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CaptureState {
    private int currentVelocity; //Tracl total packets caught in current tick
    private Map <String, Integer> ipFrequencies; // Tracks how many times IP was seen in current tick
    private  List<PacketModel> recentPackets;

    public CaptureState(){
        recentPackets = new ArrayList<>();

    }




    public void logPacket(PacketModel packet){
        currentVelocity++;
        recentPackets.add(packet);

        if (ipFrequencies.get(packet.getSourceIp()) != null){
            int currentCount = ipFrequencies.get(packet.getSourceIp());
            ipFrequencies.put(packet.getSourceIp(), currentCount+1);
        }
        else{
            ipFrequencies.put(packet.getSourceIp(), 1);
        }



    }

    public void resetState(){
        currentVelocity = 0;
        ipFrequencies.clear();
        recentPackets.clear();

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
