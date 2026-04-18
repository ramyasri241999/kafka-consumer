package com.epam.demo.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {
	
	@KafkaListener(topics="OrderTopic")
	public void consumer(String message) {
		System.out.println("Received message: " + message);
	}

}
