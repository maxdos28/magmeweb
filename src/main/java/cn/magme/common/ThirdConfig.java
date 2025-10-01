package cn.magme.common;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 第三方登录配置类
 * 
 * @author magme
 * @version 1.0
 */
@Component
@ConfigurationProperties(prefix = "magme.third")
public class ThirdConfig {
    
    // 百度配置
    private String baiduAppid;
    private String baiduApiKey;
    private String baiduSecret;
    private String baiduRedirectUri;
    
    // 新浪配置
    private String sinaAppKey;
    private String sinaAppSecret;
    private String sinaRedirectUri;
    
    // 人人网配置
    private String rrAppid;
    private String rrApiKey;
    private String rrSecret;
    private String rrOauthTokenEndpoint;
    private String rrGrantType;
    private String rrResponseType;
    private String rrRedirectUri;
    
    // 开心网配置
    private String kxAppid;
    private String kxApiKey;
    private String kxSecret;
    private String kxOauthTokenEndpoint;
    private String kxGrantType;
    private String kxResponseType;
    private String kxRedirectUri;
    private String kxUserJsonUri;

    // Getters and Setters
    public String getBaiduAppid() {
        return baiduAppid;
    }

    public void setBaiduAppid(String baiduAppid) {
        this.baiduAppid = baiduAppid;
    }

    public String getBaiduApiKey() {
        return baiduApiKey;
    }

    public void setBaiduApiKey(String baiduApiKey) {
        this.baiduApiKey = baiduApiKey;
    }

    public String getBaiduSecret() {
        return baiduSecret;
    }

    public void setBaiduSecret(String baiduSecret) {
        this.baiduSecret = baiduSecret;
    }

    public String getBaiduRedirectUri() {
        return baiduRedirectUri;
    }

    public void setBaiduRedirectUri(String baiduRedirectUri) {
        this.baiduRedirectUri = baiduRedirectUri;
    }

    public String getSinaAppKey() {
        return sinaAppKey;
    }

    public void setSinaAppKey(String sinaAppKey) {
        this.sinaAppKey = sinaAppKey;
    }

    public String getSinaAppSecret() {
        return sinaAppSecret;
    }

    public void setSinaAppSecret(String sinaAppSecret) {
        this.sinaAppSecret = sinaAppSecret;
    }

    public String getSinaRedirectUri() {
        return sinaRedirectUri;
    }

    public void setSinaRedirectUri(String sinaRedirectUri) {
        this.sinaRedirectUri = sinaRedirectUri;
    }

    public String getRrAppid() {
        return rrAppid;
    }

    public void setRrAppid(String rrAppid) {
        this.rrAppid = rrAppid;
    }

    public String getRrApiKey() {
        return rrApiKey;
    }

    public void setRrApiKey(String rrApiKey) {
        this.rrApiKey = rrApiKey;
    }

    public String getRrSecret() {
        return rrSecret;
    }

    public void setRrSecret(String rrSecret) {
        this.rrSecret = rrSecret;
    }

    public String getRrOauthTokenEndpoint() {
        return rrOauthTokenEndpoint;
    }

    public void setRrOauthTokenEndpoint(String rrOauthTokenEndpoint) {
        this.rrOauthTokenEndpoint = rrOauthTokenEndpoint;
    }

    public String getRrGrantType() {
        return rrGrantType;
    }

    public void setRrGrantType(String rrGrantType) {
        this.rrGrantType = rrGrantType;
    }

    public String getRrResponseType() {
        return rrResponseType;
    }

    public void setRrResponseType(String rrResponseType) {
        this.rrResponseType = rrResponseType;
    }

    public String getRrRedirectUri() {
        return rrRedirectUri;
    }

    public void setRrRedirectUri(String rrRedirectUri) {
        this.rrRedirectUri = rrRedirectUri;
    }

    public String getKxAppid() {
        return kxAppid;
    }

    public void setKxAppid(String kxAppid) {
        this.kxAppid = kxAppid;
    }

    public String getKxApiKey() {
        return kxApiKey;
    }

    public void setKxApiKey(String kxApiKey) {
        this.kxApiKey = kxApiKey;
    }

    public String getKxSecret() {
        return kxSecret;
    }

    public void setKxSecret(String kxSecret) {
        this.kxSecret = kxSecret;
    }

    public String getKxOauthTokenEndpoint() {
        return kxOauthTokenEndpoint;
    }

    public void setKxOauthTokenEndpoint(String kxOauthTokenEndpoint) {
        this.kxOauthTokenEndpoint = kxOauthTokenEndpoint;
    }

    public String getKxGrantType() {
        return kxGrantType;
    }

    public void setKxGrantType(String kxGrantType) {
        this.kxGrantType = kxGrantType;
    }

    public String getKxResponseType() {
        return kxResponseType;
    }

    public void setKxResponseType(String kxResponseType) {
        this.kxResponseType = kxResponseType;
    }

    public String getKxRedirectUri() {
        return kxRedirectUri;
    }

    public void setKxRedirectUri(String kxRedirectUri) {
        this.kxRedirectUri = kxRedirectUri;
    }

    public String getKxUserJsonUri() {
        return kxUserJsonUri;
    }

    public void setKxUserJsonUri(String kxUserJsonUri) {
        this.kxUserJsonUri = kxUserJsonUri;
    }
}