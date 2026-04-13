/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.msgprocesssystem1;


import java.net.URI;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

/**
 *
 * @author igist
 */
public class AisWebSocketService {
    
    private static final String WS_URL = ConfigLoader.get("ais.url");
    private static final String API_KEY = ConfigLoader.get("ais.api.key");
    
    private WebSocketClient client;
    private RabbitMQService rabbitService = new RabbitMQService();
    
    public  void connect(){
        try{
        client = new WebSocketClient(new URI(WS_URL)) {
            
            @Override
            public void onOpen(ServerHandshake sh) {
                System.out.println("ais connected");
                String msg = "{"
                            + "\"APIKey\":\"" + API_KEY + "\","
                            + "\"BoundingBoxes\":[[[1.0,100.0],[5.0,105.0]]]"
                            + "}";
                System.out.println(".onOpen()" + msg);
                
                send(msg);
            }
            
            @Override
            public void onMessage(ByteBuffer message) {
               String value = StandardCharsets.UTF_8.decode(message).toString();
               
                System.out.println(".onMessage()" + value);
                
                try {
                    rabbitService.sendToTxQueue(value);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            
              @Override
            public void onMessage(String message) {
                
            }
            
            @Override
            public void onClose(int i, String string, boolean bln) {
                System.out.println("❌ CLOSED: " + i + " reason=" + string);
            }
            
            @Override
            public void onError(Exception excptn) {
               
            }
        };
        client.connectBlocking();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    
    public  void stop() {
        try {
             if(client != null && client.isOpen()){
            client.close();
        }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
       
    }
    
}
