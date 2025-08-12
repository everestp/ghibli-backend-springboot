package org.exampaper.ghbliapi.config;

import feign.codec.Encoder;
import feign.form.spring.SpringFormEncoder;
import org.springframework.beans.factory.ObjectFactory;
import org.springframework.boot.autoconfigure.http.HttpMessageConverters;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class FeignConfig {

    @Bean
    public Encoder feignEncoder() {

        return new SpringFormEncoder(
                new SpringFormEncoder(()-> new HttpMessageConverters(new RestTemplate().getMessageConverters()))
        );
    }


}
