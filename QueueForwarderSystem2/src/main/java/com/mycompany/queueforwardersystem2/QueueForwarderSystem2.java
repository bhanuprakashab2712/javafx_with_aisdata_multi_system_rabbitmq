/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.queueforwardersystem2;

/**
 *
 * @author igist
 */
public class QueueForwarderSystem2 {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        RabbitMQForwarderSystem2 rabbitMQService = new RabbitMQForwarderSystem2();
        rabbitMQService.start();
    }
}
