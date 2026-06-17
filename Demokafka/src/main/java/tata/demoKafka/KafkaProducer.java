package tata.demoKafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {
		Logger logger = LoggerFactory.getLogger(KafkaProducer.class);
		
		@Autowired
		KafkaTemplate<String, String> kafkaTemplate;
		
		public void sendData(String message)
		{
			logger.info("msg sent",message);
			kafkaTemplate.send(Beanclass.topic,message);
		}
}
