package cn.magme.common;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * QQ登录配置类
 * 
 * @author magme
 * @version 1.0
 */
@Component
@ConfigurationProperties(prefix = "magme.qq")
public class QQConfig {
    
    private String step1Url;
    private String step3Url;
    private String step5Url;
    private String appid;
    private String appkey;
    private String callback;
    private String getUserInfoUrl;

    public String getStep1Url() {
        return step1Url;
    }

    public void setStep1Url(String step1Url) {
        this.step1Url = step1Url;
    }

    public String getStep3Url() {
        return step3Url;
    }

    public void setStep3Url(String step3Url) {
        this.step3Url = step3Url;
    }

    public String getStep5Url() {
        return step5Url;
    }

    public void setStep5Url(String step5Url) {
        this.step5Url = step5Url;
    }

    public String getAppid() {
        return appid;
    }

    public void setAppid(String appid) {
        this.appid = appid;
    }

    public String getAppkey() {
        return appkey;
    }

    public void setAppkey(String appkey) {
        this.appkey = appkey;
    }

    public String getCallback() {
        return callback;
    }

    public void setCallback(String callback) {
        this.callback = callback;
    }

    public String getGetUserInfoUrl() {
        return getUserInfoUrl;
    }

    public void setGetUserInfoUrl(String getUserInfoUrl) {
        this.getUserInfoUrl = getUserInfoUrl;
    }
}