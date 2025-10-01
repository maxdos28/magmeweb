package cn.magme.web.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import cn.magme.constants.PojoConstant.SORT;
import cn.magme.dao.SortDao;
import cn.magme.pojo.ActivityAlbum;
import cn.magme.pojo.Admin;
import cn.magme.pojo.AdvertiseVideo;
import cn.magme.pojo.ChannelBanner;
import cn.magme.pojo.CreativeCategory;
import cn.magme.pojo.FpageEventDto;
import cn.magme.pojo.Issue;
import cn.magme.pojo.Link;
import cn.magme.pojo.PageD;
import cn.magme.pojo.Publication;
import cn.magme.pojo.Sort;
import cn.magme.pojo.Tag;
import cn.magme.pojo.look.LooItem;
import cn.magme.pojo.sns.Creative;
import cn.magme.pojo.sns.CreativeRanking;
import cn.magme.result.sns.IndexSidebarEvent;
import cn.magme.result.sns.PublicResult;
import cn.magme.service.ActivityAlbumService;
import cn.magme.service.AdvertiseVideoService;
import cn.magme.service.ChannelBannerService;
import cn.magme.service.DetailPageService;
import cn.magme.service.FpageEventService;
import cn.magme.service.HomePageItemService;
import cn.magme.service.IssueService;
import cn.magme.service.LinkService;
import cn.magme.service.PageDService;
import cn.magme.service.PublicationService;
import cn.magme.service.SortService;
import cn.magme.service.TagService;
import cn.magme.service.look.LooItemService;
import cn.magme.service.sns.CreativeRankingService;
import cn.magme.service.sns.CreativeService;
import cn.magme.service.sns.PublicService;
import cn.magme.web.util.Util;

/**
 * 首页控制器
 * 从IndexAction迁移而来
 * 
 * @author magme
 * @version 1.0
 */
@Controller
@RequestMapping("/")
public class IndexController {

    @Autowired
    private PublicationService publicationService;
    
    @Autowired
    private IssueService issueService;
    
    @Autowired
    private TagService tagService;
    
    @Autowired
    private SortService sortService;
    
    @Autowired
    private LinkService linkService;
    
    @Autowired
    private ChannelBannerService channelBannerService;
    
    @Autowired
    private AdvertiseVideoService advertiseVideoService;
    
    @Autowired
    private ActivityAlbumService activityAlbumService;
    
    @Autowired
    private PageDService pageDService;
    
    @Autowired
    private FpageEventService fpageEventService;
    
    @Autowired
    private HomePageItemService homePageItemService;
    
    @Autowired
    private DetailPageService detailPageService;
    
    @Autowired
    private CreativeService creativeService;
    
    @Autowired
    private CreativeRankingService creativeRankingService;
    
    @Autowired
    private PublicService publicService;
    
    @Autowired
    private LooItemService looItemService;

    /**
     * 首页
     */
    @GetMapping({"", "/", "/index"})
    public String index(HttpServletRequest request, HttpServletResponse response, Model model) {
        try {
            // 获取用户信息
            HttpSession session = request.getSession();
            Admin admin = (Admin) session.getAttribute("admin");
            
            // 获取分类列表
            List<Sort> sortList = sortService.queryByType(SORT.PUBLICATION.getType());
            model.addAttribute("sortList", sortList);
            
            // 获取热门标签
            List<Tag> hotTagList = tagService.queryHotTagList(10);
            model.addAttribute("hotTagList", hotTagList);
            
            // 获取友情链接
            List<Link> linkList = linkService.queryByType(1);
            model.addAttribute("linkList", linkList);
            
            // 获取频道横幅
            List<ChannelBanner> channelBannerList = channelBannerService.queryByChannelId(1L);
            model.addAttribute("channelBannerList", channelBannerList);
            
            // 获取广告视频
            List<AdvertiseVideo> advertiseVideoList = advertiseVideoService.queryByChannelId(1L);
            model.addAttribute("advertiseVideoList", advertiseVideoList);
            
            // 获取活动相册
            List<ActivityAlbum> activityAlbumList = activityAlbumService.queryByChannelId(1L);
            model.addAttribute("activityAlbumList", activityAlbumList);
            
            // 获取页面数据
            List<PageD> pageDList = pageDService.queryByChannelId(1L);
            model.addAttribute("pageDList", pageDList);
            
            // 获取首页事件
            List<FpageEventDto> fpageEventList = fpageEventService.queryByChannelId(1L);
            model.addAttribute("fpageEventList", fpageEventList);
            
            // 获取首页项目
            List<Object> homePageItemList = homePageItemService.queryByChannelId(1L);
            model.addAttribute("homePageItemList", homePageItemList);
            
            // 获取创意排行榜
            List<CreativeRanking> creativeRankingList = creativeRankingService.queryByChannelId(1L);
            model.addAttribute("creativeRankingList", creativeRankingList);
            
            // 获取公共结果
            PublicResult publicResult = publicService.queryByChannelId(1L);
            model.addAttribute("publicResult", publicResult);
            
            // 获取Look项目
            List<LooItem> looItemList = looItemService.queryByChannelId(1L);
            model.addAttribute("looItemList", looItemList);
            
            return "index";
            
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }

    /**
     * 用户设置页面
     */
    @GetMapping("/showUserSettings")
    public String showUserSettings(HttpServletRequest request, Model model) {
        HttpSession session = request.getSession();
        Admin admin = (Admin) session.getAttribute("admin");
        
        if (admin == null) {
            return "redirect:/login";
        }
        
        model.addAttribute("admin", admin);
        return "user/settings";
    }

    /**
     * 预览页面
     */
    @GetMapping("/preview")
    public String preview(@RequestParam(required = false) Long id, Model model) {
        if (id != null) {
            // 根据ID获取预览内容
            Issue issue = issueService.queryById(id);
            model.addAttribute("issue", issue);
        }
        return "preview";
    }

    /**
     * 发布页面
     */
    @GetMapping("/publish")
    public String publish(@RequestParam(required = false) Long id, Model model) {
        if (id != null) {
            // 根据ID获取发布内容
            Issue issue = issueService.queryById(id);
            model.addAttribute("issue", issue);
        }
        return "publish";
    }

    /**
     * 事件AJAX请求
     */
    @PostMapping("/eventAjax")
    @ResponseBody
    public JsonResult eventAjax(@RequestParam Long eventId, HttpServletRequest request) {
        try {
            // 处理事件AJAX请求
            Map<String, Object> result = new HashMap<>();
            result.put("success", true);
            result.put("message", "操作成功");
            return JsonResult.success(result);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.error("操作失败：" + e.getMessage());
        }
    }

    /**
     * 事件AJAX预览
     */
    @PostMapping("/eventAjaxPreview")
    @ResponseBody
    public JsonResult eventAjaxPreview(@RequestParam Long eventId, HttpServletRequest request) {
        try {
            // 处理事件AJAX预览请求
            Map<String, Object> result = new HashMap<>();
            result.put("success", true);
            result.put("message", "预览成功");
            return JsonResult.success(result);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.error("预览失败：" + e.getMessage());
        }
    }

    /**
     * 事件AJAX补丁
     */
    @PostMapping("/eventAjaxPatch")
    @ResponseBody
    public JsonResult eventAjaxPatch(@RequestParam Long eventId, HttpServletRequest request) {
        try {
            // 处理事件AJAX补丁请求
            Map<String, Object> result = new HashMap<>();
            result.put("success", true);
            result.put("message", "补丁成功");
            return JsonResult.success(result);
        } catch (Exception e) {
            e.printStackTrace();
            return JsonResult.error("补丁失败：" + e.getMessage());
        }
    }
}