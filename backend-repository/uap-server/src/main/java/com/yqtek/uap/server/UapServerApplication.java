package com.yqtek.uap.server;

import com.yqtek.uap.server.config.UapSsoProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(UapSsoProperties.class)
public class UapServerApplication {

    /**
     * 启动 UAP 服务
     *
     * @param: args
     * @return: void
     * @author: king546455083@gmail.com
     * @date: 2026/5/6
     */
    public static void main(String[] args) {
        SpringApplication.run(UapServerApplication.class, args);
    }
}
