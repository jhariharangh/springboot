package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.RabbitMQSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/rabbitmq/")
public class RabbitMQWebController {

    @Autowired
    RabbitMQSender rabbitMQSender;

    @GetMapping(version = "1", value = "/producer")
    public String producer(@RequestParam("name") String name, @RequestParam("userName") String userName) {

        User user =new User();
        user.setUsername(userName);
        user.setName(name);
        rabbitMQSender.send(user);

        return "Message sent to the RabbitMQ JavaInUse Successfully";
    }

}
