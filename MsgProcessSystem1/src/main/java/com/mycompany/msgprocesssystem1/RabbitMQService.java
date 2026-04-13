/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.msgprocesssystem1;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import java.nio.charset.StandardCharsets;

/**
 *
 * @author igist
 */
public class RabbitMQService {
    
     private final String HOST = ConfigLoader.get("rabbitmq.host");
//     private final String USERNAME = ConfigLoader.get("rabbitmq.username");
//    private final String PASSWORD = ConfigLoader.get("rabbitmq.password");
    private final String TX_QUEUE = ConfigLoader.get("rabbitmq.tx.queue");
    
    public  void sendToTxQueue(String msg) throws  Exception{
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost(HOST);
//           factory.setUsername(USERNAME);
//        factory.setPassword(PASSWORD);
        
        try(Connection conn = factory.newConnection();
                Channel channel = conn.createChannel()){
            
            channel.queueDeclare(TX_QUEUE,true,false,false,null);
            channel.basicPublish("", TX_QUEUE, null, msg.getBytes(StandardCharsets.UTF_8));
        }
    }
    
}
