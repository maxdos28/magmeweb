package cn.magme.web.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import cn.magme.common.JsonResult;
import cn.magme.pojo.Admin;
import cn.magme.service.AdminService;

/**
 * 用户控制器
 * 从UserAction迁移而来
 * 
 * @author magme
 * @version 1.0
 */
@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private AdminService adminService;

    /**
     * 用户验证
     */
    @PostMapping("/validateUserJson")
    @ResponseBody
    public JsonResult validateUserJson(@RequestParam String username, 
                                     @RequestParam String password,
                                     HttpServletRequest request) {
        try {
            Admin admin = adminService.validateUser(username, password);
            if (admin != null) {
                HttpSession session = request.getSession();
                session.setAttribute("admin", admin);
                return JsonResult.success("登录成功", admin);
            } else {
                return JsonResult.error("用户名或密码错误");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.error("登录失败：" + e.getMessage());
        }
    }

    /**
     * 用户注册
     */
    @PostMapping("/registerJson")
    @ResponseBody
    public JsonResult registerJson(@RequestParam String username,
                                 @RequestParam String password,
                                 @RequestParam String email,
                                 HttpServletRequest request) {
        try {
            Admin admin = new Admin();
            admin.setUsername(username);
            admin.setPassword(password);
            admin.setEmail(email);
            
            boolean success = adminService.register(admin);
            if (success) {
                return JsonResult.success("注册成功");
            } else {
                return JsonResult.error("注册失败，用户名可能已存在");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.error("注册失败：" + e.getMessage());
        }
    }

    /**
     * 用户登录
     */
    @PostMapping("/loginJson")
    @ResponseBody
    public JsonResult loginJson(@RequestParam String username,
                              @RequestParam String password,
                              HttpServletRequest request) {
        try {
            Admin admin = adminService.validateUser(username, password);
            if (admin != null) {
                HttpSession session = request.getSession();
                session.setAttribute("admin", admin);
                return JsonResult.success("登录成功", admin);
            } else {
                return JsonResult.error("用户名或密码错误");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.error("登录失败：" + e.getMessage());
        }
    }

    /**
     * 自动登录
     */
    @PostMapping("/autoLoginJson")
    @ResponseBody
    public JsonResult autoLoginJson(@RequestParam String token,
                                  HttpServletRequest request) {
        try {
            Admin admin = adminService.autoLogin(token);
            if (admin != null) {
                HttpSession session = request.getSession();
                session.setAttribute("admin", admin);
                return JsonResult.success("自动登录成功", admin);
            } else {
                return JsonResult.error("自动登录失败");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.error("自动登录失败：" + e.getMessage());
        }
    }

    /**
     * 用户登出
     */
    @PostMapping("/logoutJson")
    @ResponseBody
    public JsonResult logoutJson(HttpServletRequest request) {
        try {
            HttpSession session = request.getSession();
            session.removeAttribute("admin");
            session.invalidate();
            return JsonResult.success("登出成功");
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.error("登出失败：" + e.getMessage());
        }
    }

    /**
     * 用户访问
     */
    @GetMapping("/visit")
    public String visit(@RequestParam(required = false) Long userId, Model model) {
        if (userId != null) {
            Admin admin = adminService.queryById(userId);
            model.addAttribute("user", admin);
        }
        return "user/visit";
    }

    /**
     * 获取更多用户动态
     */
    @PostMapping("/moreUserFeedAjax")
    @ResponseBody
    public JsonResult moreUserFeedAjax(@RequestParam Long userId,
                                     @RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "10") int size) {
        try {
            // 获取用户动态逻辑
            return JsonResult.success("获取成功");
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.error("获取失败：" + e.getMessage());
        }
    }

    /**
     * 获取读者信息
     */
    @PostMapping("/getReaderJson")
    @ResponseBody
    public JsonResult getReaderJson(@RequestParam Long readerId) {
        try {
            Admin reader = adminService.queryById(readerId);
            if (reader != null) {
                return JsonResult.success("获取成功", reader);
            } else {
                return JsonResult.error("读者不存在");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.error("获取失败：" + e.getMessage());
        }
    }
}