package tn.itbs.energieservice.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;

@Configuration
public class RabbitConfig {
    @Bean
    public TopicExchange exchange1() {
        return new TopicExchange("pompage.exchange", true, false);
    }

    @Bean
    public JacksonJsonMessageConverter convertisseur() {
        return new JacksonJsonMessageConverter();
    }
}