package cn.magme.dao;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import cn.magme.pojo.Admin;

/**
 * 管理员DAO接口
 * 
 * @author magme
 * @version 1.0
 */
@Mapper
public interface AdminDao {
    
    /**
     * 根据用户名和密码查询用户
     */
    Admin validateUser(@Param("username") String username, @Param("password") String password);
    
    /**
     * 根据ID查询用户
     */
    Admin queryById(@Param("id") Long id);
    
    /**
     * 根据用户名查询用户
     */
    Admin queryByUsername(@Param("username") String username);
    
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
    int delete(@Param("id") Long id);
    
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