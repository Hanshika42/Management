package com.event.management.config;

import org.springframework.context.annotation.Bean;

Public class Passwordconfig{
    @Bean
    public passwordEncoder passwordEncoder(){
        return new BCyptpasswordEncoder();
    }
}