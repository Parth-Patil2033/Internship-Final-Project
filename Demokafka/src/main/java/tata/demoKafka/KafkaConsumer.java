package tata.demoKafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {
		public Logger logger = LoggerFactory.getLogger(KafkaConsumer.class);
		
		public void consumer(String message) 
		{
			logger.info(message);
		}
}
