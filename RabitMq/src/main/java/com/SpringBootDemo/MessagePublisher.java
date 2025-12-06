package com.SpringBootDemo;

import java.util.Date;
import java.util.UUID;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class MessagePublisher {
	
	@Autowired
	RabbitTemplate  rabbitTemplate;
	@PostMapping("/publish")
	public String publishMesage(@RequestBody CustomMessage customMessage) {
		customMessage.setMessageId(UUID.randomUUID().toString());
		customMessage.setMessageDate(new Date());
		try {
		rabbitTemplate.convertAndSend(MQConfig.EXCHANGE,
				MQConfig.ROUTING_KEY,customMessage);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return "message_Published";
		
	}
}
