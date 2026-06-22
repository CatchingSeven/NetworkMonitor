package io.github.catchingseven.netmonitor.model;

public class PacketModel {
    private final long timestamp;
    private final String sourceIp;
    private final String destIp;
    private final String protocol;
    private final int packetSize;
    private final int sourcePort;
    private final int destPort;

    public PacketModel(long timestamp, String sourceIp, String destIp, String protocol, int packetSize, int sourcePort, int destPort) {
        this.timestamp = timestamp;
        this.sourceIp = sourceIp;
        this.destIp = destIp;
        this.protocol = protocol;
        this.packetSize = packetSize;
        this.sourcePort = sourcePort;
        this.destPort = destPort;
    }


    public long getTimestamp() {
        return timestamp;
    }

    public String getSourceIp(){
        return sourceIp;
    }

    public String getDestIp(){
        return destIp;
    }

    public String getProtocol(){
        return protocol;
    }

    public int getPacketSize(){
        return packetSize;
    }

    public int getSourcePort(){
        return sourcePort;
    }

    public int getDestPort(){
        return destPort;
    }


}
