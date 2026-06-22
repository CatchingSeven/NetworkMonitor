package io.github.catchingseven.netmonitor.engine;
import io.github.catchingseven.netmonitor.core.CaptureState;
import io.github.catchingseven.netmonitor.model.PacketModel;
import org.pcap4j.core.*;
import org.pcap4j.packet.IpV4Packet;
import org.pcap4j.packet.Packet;

import java.io.EOFException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;


public class NetworkCaptureEngine {
    private PcapNetworkInterface selectedDevice;
    private  PcapHandle captureHandle;
    private boolean isRunning;
    private PacketListener listener;
    private final CaptureState state;

    public NetworkCaptureEngine(CaptureState state){
        this.state = state;
    }

    public List<PcapNetworkInterface> discoverInterfaces(){


        return null; //temporarily returning null to keep compiler happy
    }

    public void startCapture(PcapNetworkInterface selectedDevice, boolean promiscuousMode){

    }






}
