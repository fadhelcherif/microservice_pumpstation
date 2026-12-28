package tn.itbs.eauservice.Config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Bean
    public Queue queue1() {
        return QueueBuilder.durable("surconsommation.queue")
                .deadLetterExchange("")
                .deadLetterRoutingKey("surconsommation.dlq")
                .build();
    }

    @Bean
    public Queue dlq() {
        return new Queue("surconsommation.dlq", true);
    }

    @Bean
    public TopicExchange exchange1() {
        return new TopicExchange("pompage.exchange", true, false);
    }

    @Bean
    public Binding binding1(Queue queue1, TopicExchange exchange1) {
        return BindingBuilder.bind(queue1).to(exchange1).with("surconsommation.key");
    }

    @Bean
    public JacksonJsonMessageConverter convertisseur() {
        return new JacksonJsonMessageConverter();
    }
}