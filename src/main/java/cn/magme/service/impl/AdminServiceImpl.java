package cn.magme.service.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import cn.magme.dao.AdminDao;
import cn.magme.pojo.Admin;
import cn.magme.service.AdminService;

/**
 * 管理员服务实现类
 * 
 * @author magme
 * @version 1.0
 */
@Service
@Transactional
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminDao adminDao;

    @Override
    public Admin validateUser(String username, String password) {
        return adminDao.validateUser(username, password);
    }

    @Override
    public Admin autoLogin(String token) {
        // 实现自动登录逻辑
        // 这里可以根据token查询用户信息
        return null;
    }

    @Override
    public boolean register(Admin admin) {
        try {
            // 检查用户名是否已存在
            Admin existingUser = adminDao.queryByUsername(admin.getUsername());
            if (existingUser != null) {
                return false;
            }
            
            // 插入新用户
            int result = adminDao.insert(admin);
            return result > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Admin queryById(Long id) {
        return adminDao.queryById(id);
    }

    @Override
    public Admin queryByUsername(String username) {
        return adminDao.queryByUsername(username);
    }

    @Override
    public int insert(Admin admin) {
        return adminDao.insert(admin);
    }

    @Override
    public int update(Admin admin) {
        return adminDao.update(admin);
    }

    @Override
    public int delete(Long id) {
        return adminDao.delete(id);
    }

    @Override
    public List<Admin> queryAll() {
        return adminDao.queryAll();
    }

    @Override
    public List<Admin> queryByPage(Map<String, Object> params) {
        return adminDao.queryByPage(params);
    }

    @Override
    public int count(Map<String, Object> params) {
        return adminDao.count(params);
    }
}