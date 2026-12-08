package org.ikigaidigital.timedeposit.config;

import org.ikigaidigital.timedeposit.domain.TimeDepositCalculator;
import org.ikigaidigital.timedeposit.application.TimeDepositRepository;
import org.ikigaidigital.timedeposit.application.TimeDepositService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {
    @Bean
    TimeDepositCalculator timeDepositCalculator() {
        return new TimeDepositCalculator();
    }
}
