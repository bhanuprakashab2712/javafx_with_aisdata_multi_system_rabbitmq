/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.queueforwardersystem2;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;
import java.nio.charset.StandardCharsets;

/**
 *
 * @author igist
 */
public class RabbitMQForwarderSystem2 {
    
    private final String HOST = "localhost";
//    private final String USERNAME = "myuser";
//    private final String PASSWORD = "mypassword";

    private final String TX_QUEUE = "TxQueue";
    private final String RX_QUEUE = "RxQueue";
    
    public  void start() {
        new Thread(() -> {
            
                try {
                    ConnectionFactory factory = new ConnectionFactory();
                    factory.setHost(HOST);
//                    factory.setUsername(USERNAME);
//                    factory.setPassword(PASSWORD);
                    
                    Connection conn = factory.newConnection();
                    Channel channel = conn.createChannel();
                    
                    channel.queueDeclare(TX_QUEUE,false,false,false,null);
                    channel.queueDeclare(RX_QUEUE,false,false,false,null);
                    
                    DeliverCallback callback = (callTag,delivery) -> {
                        String message =  new String(delivery.getBody(),StandardCharsets.UTF_8);
                        
                        System.err.println("from tx");
                        
                        //forward
                        channel.basicPublish("", RX_QUEUE, null, message.getBytes());
                        
                        System.out.println("to rx");
                    };
                    channel.basicConsume(TX_QUEUE, true,callback,callTag -> {});
                   
                } catch (Exception e) {
                    e.printStackTrace();
                }
                
            
        }).start();
    }
    
}
