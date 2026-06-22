package io.github.catchingseven.netmonitor.ui;

import io.github.catchingseven.netmonitor.core.CaptureState;
import io.github.catchingseven.netmonitor.model.PacketModel;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.LineChart;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.event.ActionEvent;

public class DashboardController {
    private TableView<PacketModel> packetModelTableView;
    private LineChart<String, Number> frequencyChart;
    private BarChart<String, Number> topIpChart;
    private Button startBtn;
    private Button stopBtn;
    private ComboBox<String> interfaceSelector;
    private Timeline gameLoop;
    private  CaptureState state;

    public void setCaptureState(CaptureState state){
        this.state = state;

    }

    public void initialize(){

    }

    public void handleStartAction(ActionEvent event){


    }

    public void handleStopAction(ActionEvent event){

    }

    private void updateFrame(){

    }


}
