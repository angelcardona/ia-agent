package com.rexperience.menu_ai_agent;

import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.web.bind.annotation.RestController;

@RestController
@EnableDiscoveryClient
public class TestAplication {

    public String test(){
        return "Test from ai-menu application";
    }

}
