package io.github.catchingseven.netmonitor;

import io.github.catchingseven.netmonitor.core.CaptureState;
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
    public static void main(String[] args)  {
        CaptureState captureState = new CaptureState();
        NetworkCaptureEngine networkCaptureEngine = new NetworkCaptureEngine(captureState);
        DashboardController controller = new DashboardController();
        controller.setCaptureState(captureState);






    }


}