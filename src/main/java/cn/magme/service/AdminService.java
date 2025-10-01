package cn.magme.service;

import java.util.List;
import java.util.Map;

import cn.magme.pojo.Admin;

/**
 * 管理员服务接口
 * 
 * @author magme
 * @version 1.0
 */
public interface AdminService {
    
    /**
     * 验证用户登录
     */
    Admin validateUser(String username, String password);
    
    /**
     * 自动登录
     */
    Admin autoLogin(String token);
    
    /**
     * 用户注册
     */
    boolean register(Admin admin);
    
    /**
     * 根据ID查询用户
     */
    Admin queryById(Long id);
    
    /**
     * 根据用户名查询用户
     */
    Admin queryByUsername(String username);
    
    /**
     * 插入用户
     */
    int insert(Admin admin);
    
    /**
     * 更新用户
     */
    int update(Admin admin);
    
    /**
     * 删除用户
     */
    int delete(Long id);
    
    /**
     * 查询所有用户
     */
    List<Admin> queryAll();
    
    /**
     * 分页查询用户
     */
    List<Admin> queryByPage(Map<String, Object> params);
    
    /**
     * 统计用户数量
     */
    int count(Map<String, Object> params);
}