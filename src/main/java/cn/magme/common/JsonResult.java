package cn.magme.common;

import java.util.HashMap;
import java.util.Map;

/**
 * JSON结果封装类
 * 
 * @author magme
 * @version 1.0
 */
public class JsonResult {
    
    private boolean success;
    private String message;
    private Object data;
    
    public JsonResult() {}
    
    public JsonResult(boolean success, String message, Object data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }
    
    public static JsonResult success() {
        return new JsonResult(true, "操作成功", null);
    }
    
    public static JsonResult success(Object data) {
        return new JsonResult(true, "操作成功", data);
    }
    
    public static JsonResult success(String message, Object data) {
        return new JsonResult(true, message, data);
    }
    
    public static JsonResult error(String message) {
        return new JsonResult(false, message, null);
    }
    
    public static JsonResult error(String message, Object data) {
        return new JsonResult(false, message, data);
    }
    
    public Map<String, Object> toMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("success", success);
        map.put("message", message);
        if (data != null) {
            map.put("data", data);
        }
        return map;
    }
    
    // Getters and Setters
    public boolean isSuccess() {
        return success;
    }
    
    public void setSuccess(boolean success) {
        this.success = success;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public Object getData() {
        return data;
    }
    
    public void setData(Object data) {
        this.data = data;
    }
}