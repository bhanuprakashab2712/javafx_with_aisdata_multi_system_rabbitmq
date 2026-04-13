/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.msgprocesssystem1;


import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

/**
 * FXML Controller class
 *
 * @author igist
 */
public class ProducerSystemController  {

    @FXML
    private Label statusLabel;
    
    
    private  boolean  isRuning = false;
    
    AisWebSocketService aiservice = new AisWebSocketService();
    
//    @FXML
//    public void initialize() {
//        // TODO
//    }    
    
    @FXML
    public void startProducer(){
        if(isRuning) return;
        
        isRuning = true;
        
        new Thread(() -> {
            try{
                            
            aiservice.connect();
                
            }catch(Exception e){
                e.printStackTrace();
            }

        }).start();
        
        statusLabel.setText("Status: Running");
        
    }
    
    
    @FXML
    public void stopProducer(){
          statusLabel.setText("Status: Stopped");
          aiservice.stop();
    }
    
}
