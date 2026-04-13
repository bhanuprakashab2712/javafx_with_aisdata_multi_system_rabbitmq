/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.msgprocesssystem2;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;
import java.nio.charset.StandardCharsets;
import java.util.function.Consumer;

/**
 *
 * @author igist
 */
public class RabbitMQService {
    
    private final String HOST = "localhost";
//    private final String USERNAME = "myuser";
//    private final String PASSWORD = "mypassword";

    private final String RX_QUEUE = "RxQueue";
    
    public  void consumeFromRxQueue(Consumer<String> callback){
        try {
            ConnectionFactory factory = new ConnectionFactory();
            factory.setHost(HOST);
//            factory.setUsername(USERNAME);
//            factory.setPassword(PASSWORD);
            
            Connection conn = factory.newConnection();
            Channel channel = conn.createChannel();
            
            channel.queueDeclare(RX_QUEUE,false,false,false,null);
            
            DeliverCallback deliverCallback = (callTag, delivery) -> {
                String msg = new String(delivery.getBody(),StandardCharsets.UTF_8);
                callback.accept(msg);
            };
            
            channel.basicConsume(RX_QUEUE, true, deliverCallback,callTag ->{});
                    
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    
}
