package cn.magme.web.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import cn.magme.common.SystemProp;
import cn.magme.common.QQConfig;
import cn.magme.common.ThirdConfig;

/**
 * 系统属性配置类
 * 
 * @author magme
 * @version 1.0
 */
@Configuration
public class SystemPropConfig {

    @Bean
    @ConfigurationProperties(prefix = "magme")
    public SystemProp systemProp() {
        return new SystemProp();
    }

    @Bean
    @ConfigurationProperties(prefix = "magme.qq")
    public QQConfig qqConfig() {
        return new QQConfig();
    }

    @Bean
    @ConfigurationProperties(prefix = "magme.third")
    public ThirdConfig thirdConfig() {
        return new ThirdConfig();
    }
}