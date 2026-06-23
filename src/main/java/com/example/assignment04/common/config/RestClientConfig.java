package com.example.assignment04.common.config;

// 스프링에서 kosis api를 사용하려면 http 요청이 필요한데, 그 역할이 이 클래스이다. 빈 등록을 하여 스프링에서 의존성 주입 및 다뤄주기 때문에 설정하는 것이다.

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestClient;
import java.util.Arrays;

@Configuration
public class RestClientConfig { //spring 설정된 클래스, Bean 등록 코드 실행
    @Bean("kosisRestClient") // RestClient 객체를 Bean등록, 이름은 kosisRestClient이다.
    public RestClient kosisRestClient() {
        MappingJackson2HttpMessageConverter converter =new MappingJackson2HttpMessageConverter(); //json을 java 객체로 변환하는 변환기 생성

        converter.setSupportedMediaTypes(Arrays.asList(MediaType.APPLICATION_JSON, MediaType.TEXT_HTML));
        return RestClient.builder().messageConverters(converters -> {converters.add(0,converter);
        }).build();
    }
}
