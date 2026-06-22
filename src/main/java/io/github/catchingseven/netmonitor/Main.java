package io.github.catchingseven.netmonitor;

import io.github.catchingseven.netmonitor.core.CaptureState;
import io.github.catchingseven.netmonitor.model.PacketModel;
import io.github.catchingseven.netmonitor.ui.DashboardController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.pcap4j.core.*;
import org.pcap4j.packet.*;

import java.io.EOFException;
import java.net.*;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeoutException;

import io.github.catchingseven.netmonitor.engine.NetworkCaptureEngine;

public class Main {
    public static void main(String[] args) throws UnknownHostException, PcapNativeException, NotOpenException, InterruptedException {
        CaptureState captureState = new CaptureState();
        NetworkCaptureEngine networkCaptureEngine = new NetworkCaptureEngine(captureState);
        DashboardController controller = new DashboardController();
        controller.setCaptureState(captureState);

        InetAddress addr = InetAddress.getByName("192.168.20.5");
        PcapNetworkInterface nif = Pcaps.getDevByAddress(addr);

        networkCaptureEngine.startCapture(nif, true, 1000 );

        List<PacketModel> recentPackets = captureState.getRecentPackets();
        for (int i = 0;i < recentPackets.size();i++){
            System.out.println("Src IP: " + recentPackets.get(i).getSourceIp());
            System.out.println("Timestamp: " + recentPackets.get(i).getTimestamp());
            System.out.println("Src IP: " + recentPackets.get(i).getSourceIp());
            System.out.println("Dest IP: " + recentPackets.get(i).getDestIp());
            System.out.println("Protocol: " + recentPackets.get(i).getProtocol());
            System.out.println("Size: " + recentPackets.get(i).getPacketSize());
            System.out.println("Src Port: " + recentPackets.get(i).getSourcePort());
            System.out.println("Dest Port: " + recentPackets.get(i).getDestPort());
        }






    }


}