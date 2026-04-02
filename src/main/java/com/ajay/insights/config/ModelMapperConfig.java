package com.ajay.insights.config;

import com.ajay.insights.dto.UserDto;
import com.ajay.insights.entity.User;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {
    @Bean
    public ModelMapper mapper(){
        ModelMapper mapper = new ModelMapper();
        mapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT)
                .setSkipNullEnabled(true);

        mapper.typeMap(User.class, UserDto.class).addMappings(m -> {
            m.skip(UserDto::setPassword);
        });
        return new ModelMapper();
    }
}
