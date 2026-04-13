/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.msgprocesssystem2;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import org.json.JSONObject;

/**
 * FXML Controller class
 *
 * @author igist
 */
public class ConsumerSystemController  {

    @FXML
    private ListView<String> messageList;
    
    private RabbitMQService rabbitService = new RabbitMQService();
    
    @FXML
    public void initialize() {
       startConsumer();
    }    
    
   private void startConsumer() {
       DateTimeFormatter formatter = DateTimeFormatter.BASIC_ISO_DATE.ofPattern("HH:mm:ss");
        new Thread(() -> {
            rabbitService.consumeFromRxQueue(msg -> {
                Platform.runLater(() -> {
                    String currentTime = LocalDateTime.now().format(formatter);
                    String displayData = extractImportantData(msg);
                    messageList.getItems().add(displayData+ " | "+currentTime);
                });
            });
        }).start();
    }
   

private String extractImportantData(String msg) {

    try {
        JSONObject obj = new JSONObject(msg);

        if (!obj.has("Message")) return "Invalid Data";

        JSONObject message = obj.getJSONObject("Message");

        // 📍 Position data
        if (message.has("PositionReport")) {
            JSONObject pos = message.getJSONObject("PositionReport");

            String mmsi = String.valueOf(pos.optLong("MMSI"));
            double lat = pos.optDouble("Latitude");
            double lon = pos.optDouble("Longitude");

            return "MMSI:" + mmsi + " | Lat:" + lat + " | Lon:" + lon;
        }

        // 🚢 Static data
        if (message.has("StaticData")) {
            JSONObject stat = message.getJSONObject("StaticData");

            String mmsi = String.valueOf(stat.optLong("MMSI"));
            String name = stat.optString("ShipName");

            return "MMSI:" + mmsi + " | Ship:" + name;
        }else{
            try {
        JSONObject objs = new JSONObject(msg);

        JSONObject meta = objs.getJSONObject("MetaData");

        String mmsi = String.valueOf(meta.optLong("MMSI"));
        double lat = meta.optDouble("latitude");
        double lon = meta.optDouble("longitude");

        return "MMSI:" + mmsi +
               " | Lat:" + lat +
               " | Lon:" + lon;

    } catch (Exception e) {
        return "Parse Error";
    }
        }

    } catch (Exception e) {
        return "Parse Error";
    }

    
}
    
}
