package io.github.catchingseven.netmonitor.engine;
import io.github.catchingseven.netmonitor.core.CaptureState;
import io.github.catchingseven.netmonitor.model.PacketModel;
import org.pcap4j.core.*;
import org.pcap4j.packet.IpV4Packet;
import org.pcap4j.packet.Packet;
import org.pcap4j.packet.TcpPacket;

import java.io.EOFException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.ProtocolException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;


public class NetworkCaptureEngine {
    private PcapNetworkInterface selectedDevice; //Variable useless
    private  PcapHandle captureHandle;
    private boolean isRunning;
    private PacketListener listener;
    private final CaptureState state;

    public NetworkCaptureEngine(CaptureState state){
        this.state = state;
    }

    public List<PcapNetworkInterface> discoverInterfaces() throws PcapNativeException {
        List<PcapNetworkInterface> devices = Pcaps.findAllDevs();


        return devices;
    }

    public void startCapture(PcapNetworkInterface selectedDevice, boolean promiscuousMode, int count) throws PcapNativeException, NotOpenException, InterruptedException {
        isRunning = true;
        PcapNetworkInterface.PromiscuousMode mode;
        if (promiscuousMode){
             mode = PcapNetworkInterface.PromiscuousMode.PROMISCUOUS;

        }
        else {
            mode = PcapNetworkInterface.PromiscuousMode.NONPROMISCUOUS;

        }

        captureHandle = selectedDevice.openLive(65536, mode, 10);

        listener = new PacketListener() {
            @Override
            public void gotPacket(Packet packet) {
                String sourceIp = "N/A";
                String destIp = "N/A";
                int srcPort = 0;
                int dstPort = 0;
                String protocol = "N/A";

                IpV4Packet ipV4Packet = packet.get(IpV4Packet.class);
                long timestamp = captureHandle.getTimestamp().getTime();
                int packetSize = packet.length();


                if (ipV4Packet != null) {
                    sourceIp = String.valueOf(ipV4Packet.getHeader().getSrcAddr());
                    destIp = String.valueOf(ipV4Packet.getHeader().getDstAddr());
                    protocol = ipV4Packet.getHeader().getProtocol().name();
                }
                TcpPacket tcpPacket = packet.get(TcpPacket.class);

                if (tcpPacket != null){
                    srcPort = tcpPacket.getHeader().getSrcPort().valueAsInt();
                    dstPort = tcpPacket.getHeader().getDstPort().valueAsInt();
                }



                PacketModel packetModel = new PacketModel(timestamp, sourceIp, destIp, protocol, packetSize, srcPort, dstPort );
                state.logPacket(packetModel);



            }
        };

        captureHandle.loop(count, listener);










    }

    public void stopCapture() throws NotOpenException {
        isRunning = false;
        if (captureHandle != null && captureHandle.isOpen()) {
            captureHandle.breakLoop();
            captureHandle.close();
        }
    }



    public PcapNetworkInterface getSelectedDevice(){
        return selectedDevice;
    }

    public PacketListener getListener() {
        return listener;
    }

    public PcapHandle getCaptureHandle() {
        return captureHandle;
    }

    public boolean isRunning() {
        return isRunning;
    }
}
