package cn.magme.common;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 系统属性配置类
 * 
 * @author magme
 * @version 1.0
 */
@Component
@ConfigurationProperties(prefix = "magme")
public class SystemProp {
    
    private String domain;
    private String appServerUrl;
    private String staticServerUrl;
    private String staticLocalUrl;
    private String pageCacheTimeout;
    
    // 文件路径配置
    private String magLocalUrl;
    private String magLocalUrlTmp;
    private String magLocalPdf;
    private String magServerUrl;
    private String sampleLocalUrl;
    private String sampleLocalUrlTmp;
    private String sampleServerUrl;
    private String profileLocalUrl;
    private String profileLocalUrlTmp;
    private String profileServerUrl;
    private String profileServerUrlTmp;
    private String publishProfileLocalUrl;
    private String publishProfileLocalUrlTmp;
    private String publishProfileServerUrl;
    private String publishProfileServerUrlTmp;
    private String imageLocalUrl;
    private String tagLocalUrl;
    private String tagServerUrl;
    private String eventLocalUrl;
    private String eventServerUrl;
    private String fpageLocalUrl;
    private String fpageServerUrl;
    private String creativeImgUrl;
    private String creativeImgServerUrl;
    private String adProfileLocalUrl;
    private String adProfileLocalUrlTmp;
    private String adProfileServerUrl;
    private String adProfileServerUrlTmp;
    private String adLocalUrl;
    private String adServerUrl;
    private String friendLinkImage;
    private String friendLinkImageUrl;
    private String newPublisherLocalUrl;
    private String newPublisherServerUrl;
    private String activityAlbumLocalUrl;
    private String activityAlbumServerUrl;
    private String pageDLocalUrl;
    private String pageDServerUrl;
    private String interactiveContentLocalUrl;
    private String interactiveContentServerUrl;
    
    // 索引路径配置
    private String indexPublicationLocalUrl;
    private String indexCommentLocalUrl;
    private String indexUserLocalUrl;
    private String indexPublisherLocalUrl;
    private String indexIssueLocalUrl;
    private String indexUserImageLocalUrl;
    private String indexCreativeLocalUrl;
    private String indexSnsLucenePathLocalUrl;
    private String indexFpageEventLocalUrl;
    private String indexPhoenixArticleLocalUrl;
    
    // 其他配置
    private String iosPushPathLocalUrl;
    private String magJobPwd;
    private String magJobUser;
    private String magJobIp;
    private String reDealJpgSwfCmd;
    private String swfCmd;
    private String swfCmdErrAppend;
    private String pdfToJpg;
    private String pdfNormal;
    private String pdfChop;
    private String pdfMerge;
    private String issueWidth;
    private String backIssueWidth;
    private String issueWidth1;
    private String issueHeight1;
    private String issueWidth2;
    private String issueHeight2;
    private String issueWidth3;
    private String issueHeight3;
    private String flvTransferCmd;
    private String swfReTransferCmd;
    private String tmpswfDir;
    private String xpdfLanguageDir;
    private String isStat;
    private String fileFilterPath;
    private String systemVersion;
    private String jpgTranferCmd;
    private String noPrintPdf;
    private String videoTransferToMp4;
    private String siteMapPath;
    private String appleReceiptUrl;
    private String appleSandBoxUrl;
    private String kaiJieAppUrl;
    private String phoenixFilePath;
    private String magicEditorPath;
    private String statServerUrl;

    // Getters and Setters
    public String getDomain() {
        return domain;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public String getAppServerUrl() {
        return appServerUrl;
    }

    public void setAppServerUrl(String appServerUrl) {
        this.appServerUrl = appServerUrl;
    }

    public String getStaticServerUrl() {
        return staticServerUrl;
    }

    public void setStaticServerUrl(String staticServerUrl) {
        this.staticServerUrl = staticServerUrl;
    }

    public String getStaticLocalUrl() {
        return staticLocalUrl;
    }

    public void setStaticLocalUrl(String staticLocalUrl) {
        this.staticLocalUrl = staticLocalUrl;
    }

    public String getPageCacheTimeout() {
        return pageCacheTimeout;
    }

    public void setPageCacheTimeout(String pageCacheTimeout) {
        this.pageCacheTimeout = pageCacheTimeout;
    }

    public String getMagLocalUrl() {
        return magLocalUrl;
    }

    public void setMagLocalUrl(String magLocalUrl) {
        this.magLocalUrl = magLocalUrl;
    }

    public String getMagLocalUrlTmp() {
        return magLocalUrlTmp;
    }

    public void setMagLocalUrlTmp(String magLocalUrlTmp) {
        this.magLocalUrlTmp = magLocalUrlTmp;
    }

    public String getMagLocalPdf() {
        return magLocalPdf;
    }

    public void setMagLocalPdf(String magLocalPdf) {
        this.magLocalPdf = magLocalPdf;
    }

    public String getMagServerUrl() {
        return magServerUrl;
    }

    public void setMagServerUrl(String magServerUrl) {
        this.magServerUrl = magServerUrl;
    }

    public String getSampleLocalUrl() {
        return sampleLocalUrl;
    }

    public void setSampleLocalUrl(String sampleLocalUrl) {
        this.sampleLocalUrl = sampleLocalUrl;
    }

    public String getSampleLocalUrlTmp() {
        return sampleLocalUrlTmp;
    }

    public void setSampleLocalUrlTmp(String sampleLocalUrlTmp) {
        this.sampleLocalUrlTmp = sampleLocalUrlTmp;
    }

    public String getSampleServerUrl() {
        return sampleServerUrl;
    }

    public void setSampleServerUrl(String sampleServerUrl) {
        this.sampleServerUrl = sampleServerUrl;
    }

    public String getProfileLocalUrl() {
        return profileLocalUrl;
    }

    public void setProfileLocalUrl(String profileLocalUrl) {
        this.profileLocalUrl = profileLocalUrl;
    }

    public String getProfileLocalUrlTmp() {
        return profileLocalUrlTmp;
    }

    public void setProfileLocalUrlTmp(String profileLocalUrlTmp) {
        this.profileLocalUrlTmp = profileLocalUrlTmp;
    }

    public String getProfileServerUrl() {
        return profileServerUrl;
    }

    public void setProfileServerUrl(String profileServerUrl) {
        this.profileServerUrl = profileServerUrl;
    }

    public String getProfileServerUrlTmp() {
        return profileServerUrlTmp;
    }

    public void setProfileServerUrlTmp(String profileServerUrlTmp) {
        this.profileServerUrlTmp = profileServerUrlTmp;
    }

    public String getPublishProfileLocalUrl() {
        return publishProfileLocalUrl;
    }

    public void setPublishProfileLocalUrl(String publishProfileLocalUrl) {
        this.publishProfileLocalUrl = publishProfileLocalUrl;
    }

    public String getPublishProfileLocalUrlTmp() {
        return publishProfileLocalUrlTmp;
    }

    public void setPublishProfileLocalUrlTmp(String publishProfileLocalUrlTmp) {
        this.publishProfileLocalUrlTmp = publishProfileLocalUrlTmp;
    }

    public String getPublishProfileServerUrl() {
        return publishProfileServerUrl;
    }

    public void setPublishProfileServerUrl(String publishProfileServerUrl) {
        this.publishProfileServerUrl = publishProfileServerUrl;
    }

    public String getPublishProfileServerUrlTmp() {
        return publishProfileServerUrlTmp;
    }

    public void setPublishProfileServerUrlTmp(String publishProfileServerUrlTmp) {
        this.publishProfileServerUrlTmp = publishProfileServerUrlTmp;
    }

    public String getImageLocalUrl() {
        return imageLocalUrl;
    }

    public void setImageLocalUrl(String imageLocalUrl) {
        this.imageLocalUrl = imageLocalUrl;
    }

    public String getTagLocalUrl() {
        return tagLocalUrl;
    }

    public void setTagLocalUrl(String tagLocalUrl) {
        this.tagLocalUrl = tagLocalUrl;
    }

    public String getTagServerUrl() {
        return tagServerUrl;
    }

    public void setTagServerUrl(String tagServerUrl) {
        this.tagServerUrl = tagServerUrl;
    }

    public String getEventLocalUrl() {
        return eventLocalUrl;
    }

    public void setEventLocalUrl(String eventLocalUrl) {
        this.eventLocalUrl = eventLocalUrl;
    }

    public String getEventServerUrl() {
        return eventServerUrl;
    }

    public void setEventServerUrl(String eventServerUrl) {
        this.eventServerUrl = eventServerUrl;
    }

    public String getFpageLocalUrl() {
        return fpageLocalUrl;
    }

    public void setFpageLocalUrl(String fpageLocalUrl) {
        this.fpageLocalUrl = fpageLocalUrl;
    }

    public String getFpageServerUrl() {
        return fpageServerUrl;
    }

    public void setFpageServerUrl(String fpageServerUrl) {
        this.fpageServerUrl = fpageServerUrl;
    }

    public String getCreativeImgUrl() {
        return creativeImgUrl;
    }

    public void setCreativeImgUrl(String creativeImgUrl) {
        this.creativeImgUrl = creativeImgUrl;
    }

    public String getCreativeImgServerUrl() {
        return creativeImgServerUrl;
    }

    public void setCreativeImgServerUrl(String creativeImgServerUrl) {
        this.creativeImgServerUrl = creativeImgServerUrl;
    }

    public String getAdProfileLocalUrl() {
        return adProfileLocalUrl;
    }

    public void setAdProfileLocalUrl(String adProfileLocalUrl) {
        this.adProfileLocalUrl = adProfileLocalUrl;
    }

    public String getAdProfileLocalUrlTmp() {
        return adProfileLocalUrlTmp;
    }

    public void setAdProfileLocalUrlTmp(String adProfileLocalUrlTmp) {
        this.adProfileLocalUrlTmp = adProfileLocalUrlTmp;
    }

    public String getAdProfileServerUrl() {
        return adProfileServerUrl;
    }

    public void setAdProfileServerUrl(String adProfileServerUrl) {
        this.adProfileServerUrl = adProfileServerUrl;
    }

    public String getAdProfileServerUrlTmp() {
        return adProfileServerUrlTmp;
    }

    public void setAdProfileServerUrlTmp(String adProfileServerUrlTmp) {
        this.adProfileServerUrlTmp = adProfileServerUrlTmp;
    }

    public String getAdLocalUrl() {
        return adLocalUrl;
    }

    public void setAdLocalUrl(String adLocalUrl) {
        this.adLocalUrl = adLocalUrl;
    }

    public String getAdServerUrl() {
        return adServerUrl;
    }

    public void setAdServerUrl(String adServerUrl) {
        this.adServerUrl = adServerUrl;
    }

    public String getFriendLinkImage() {
        return friendLinkImage;
    }

    public void setFriendLinkImage(String friendLinkImage) {
        this.friendLinkImage = friendLinkImage;
    }

    public String getFriendLinkImageUrl() {
        return friendLinkImageUrl;
    }

    public void setFriendLinkImageUrl(String friendLinkImageUrl) {
        this.friendLinkImageUrl = friendLinkImageUrl;
    }

    public String getNewPublisherLocalUrl() {
        return newPublisherLocalUrl;
    }

    public void setNewPublisherLocalUrl(String newPublisherLocalUrl) {
        this.newPublisherLocalUrl = newPublisherLocalUrl;
    }

    public String getNewPublisherServerUrl() {
        return newPublisherServerUrl;
    }

    public void setNewPublisherServerUrl(String newPublisherServerUrl) {
        this.newPublisherServerUrl = newPublisherServerUrl;
    }

    public String getActivityAlbumLocalUrl() {
        return activityAlbumLocalUrl;
    }

    public void setActivityAlbumLocalUrl(String activityAlbumLocalUrl) {
        this.activityAlbumLocalUrl = activityAlbumLocalUrl;
    }

    public String getActivityAlbumServerUrl() {
        return activityAlbumServerUrl;
    }

    public void setActivityAlbumServerUrl(String activityAlbumServerUrl) {
        this.activityAlbumServerUrl = activityAlbumServerUrl;
    }

    public String getPageDLocalUrl() {
        return pageDLocalUrl;
    }

    public void setPageDLocalUrl(String pageDLocalUrl) {
        this.pageDLocalUrl = pageDLocalUrl;
    }

    public String getPageDServerUrl() {
        return pageDServerUrl;
    }

    public void setPageDServerUrl(String pageDServerUrl) {
        this.pageDServerUrl = pageDServerUrl;
    }

    public String getInteractiveContentLocalUrl() {
        return interactiveContentLocalUrl;
    }

    public void setInteractiveContentLocalUrl(String interactiveContentLocalUrl) {
        this.interactiveContentLocalUrl = interactiveContentLocalUrl;
    }

    public String getInteractiveContentServerUrl() {
        return interactiveContentServerUrl;
    }

    public void setInteractiveContentServerUrl(String interactiveContentServerUrl) {
        this.interactiveContentServerUrl = interactiveContentServerUrl;
    }

    public String getIndexPublicationLocalUrl() {
        return indexPublicationLocalUrl;
    }

    public void setIndexPublicationLocalUrl(String indexPublicationLocalUrl) {
        this.indexPublicationLocalUrl = indexPublicationLocalUrl;
    }

    public String getIndexCommentLocalUrl() {
        return indexCommentLocalUrl;
    }

    public void setIndexCommentLocalUrl(String indexCommentLocalUrl) {
        this.indexCommentLocalUrl = indexCommentLocalUrl;
    }

    public String getIndexUserLocalUrl() {
        return indexUserLocalUrl;
    }

    public void setIndexUserLocalUrl(String indexUserLocalUrl) {
        this.indexUserLocalUrl = indexUserLocalUrl;
    }

    public String getIndexPublisherLocalUrl() {
        return indexPublisherLocalUrl;
    }

    public void setIndexPublisherLocalUrl(String indexPublisherLocalUrl) {
        this.indexPublisherLocalUrl = indexPublisherLocalUrl;
    }

    public String getIndexIssueLocalUrl() {
        return indexIssueLocalUrl;
    }

    public void setIndexIssueLocalUrl(String indexIssueLocalUrl) {
        this.indexIssueLocalUrl = indexIssueLocalUrl;
    }

    public String getIndexUserImageLocalUrl() {
        return indexUserImageLocalUrl;
    }

    public void setIndexUserImageLocalUrl(String indexUserImageLocalUrl) {
        this.indexUserImageLocalUrl = indexUserImageLocalUrl;
    }

    public String getIndexCreativeLocalUrl() {
        return indexCreativeLocalUrl;
    }

    public void setIndexCreativeLocalUrl(String indexCreativeLocalUrl) {
        this.indexCreativeLocalUrl = indexCreativeLocalUrl;
    }

    public String getIndexSnsLucenePathLocalUrl() {
        return indexSnsLucenePathLocalUrl;
    }

    public void setIndexSnsLucenePathLocalUrl(String indexSnsLucenePathLocalUrl) {
        this.indexSnsLucenePathLocalUrl = indexSnsLucenePathLocalUrl;
    }

    public String getIndexFpageEventLocalUrl() {
        return indexFpageEventLocalUrl;
    }

    public void setIndexFpageEventLocalUrl(String indexFpageEventLocalUrl) {
        this.indexFpageEventLocalUrl = indexFpageEventLocalUrl;
    }

    public String getIndexPhoenixArticleLocalUrl() {
        return indexPhoenixArticleLocalUrl;
    }

    public void setIndexPhoenixArticleLocalUrl(String indexPhoenixArticleLocalUrl) {
        this.indexPhoenixArticleLocalUrl = indexPhoenixArticleLocalUrl;
    }

    public String getIosPushPathLocalUrl() {
        return iosPushPathLocalUrl;
    }

    public void setIosPushPathLocalUrl(String iosPushPathLocalUrl) {
        this.iosPushPathLocalUrl = iosPushPathLocalUrl;
    }

    public String getMagJobPwd() {
        return magJobPwd;
    }

    public void setMagJobPwd(String magJobPwd) {
        this.magJobPwd = magJobPwd;
    }

    public String getMagJobUser() {
        return magJobUser;
    }

    public void setMagJobUser(String magJobUser) {
        this.magJobUser = magJobUser;
    }

    public String getMagJobIp() {
        return magJobIp;
    }

    public void setMagJobIp(String magJobIp) {
        this.magJobIp = magJobIp;
    }

    public String getReDealJpgSwfCmd() {
        return reDealJpgSwfCmd;
    }

    public void setReDealJpgSwfCmd(String reDealJpgSwfCmd) {
        this.reDealJpgSwfCmd = reDealJpgSwfCmd;
    }

    public String getSwfCmd() {
        return swfCmd;
    }

    public void setSwfCmd(String swfCmd) {
        this.swfCmd = swfCmd;
    }

    public String getSwfCmdErrAppend() {
        return swfCmdErrAppend;
    }

    public void setSwfCmdErrAppend(String swfCmdErrAppend) {
        this.swfCmdErrAppend = swfCmdErrAppend;
    }

    public String getPdfToJpg() {
        return pdfToJpg;
    }

    public void setPdfToJpg(String pdfToJpg) {
        this.pdfToJpg = pdfToJpg;
    }

    public String getPdfNormal() {
        return pdfNormal;
    }

    public void setPdfNormal(String pdfNormal) {
        this.pdfNormal = pdfNormal;
    }

    public String getPdfChop() {
        return pdfChop;
    }

    public void setPdfChop(String pdfChop) {
        this.pdfChop = pdfChop;
    }

    public String getPdfMerge() {
        return pdfMerge;
    }

    public void setPdfMerge(String pdfMerge) {
        this.pdfMerge = pdfMerge;
    }

    public String getIssueWidth() {
        return issueWidth;
    }

    public void setIssueWidth(String issueWidth) {
        this.issueWidth = issueWidth;
    }

    public String getBackIssueWidth() {
        return backIssueWidth;
    }

    public void setBackIssueWidth(String backIssueWidth) {
        this.backIssueWidth = backIssueWidth;
    }

    public String getIssueWidth1() {
        return issueWidth1;
    }

    public void setIssueWidth1(String issueWidth1) {
        this.issueWidth1 = issueWidth1;
    }

    public String getIssueHeight1() {
        return issueHeight1;
    }

    public void setIssueHeight1(String issueHeight1) {
        this.issueHeight1 = issueHeight1;
    }

    public String getIssueWidth2() {
        return issueWidth2;
    }

    public void setIssueWidth2(String issueWidth2) {
        this.issueWidth2 = issueWidth2;
    }

    public String getIssueHeight2() {
        return issueHeight2;
    }

    public void setIssueHeight2(String issueHeight2) {
        this.issueHeight2 = issueHeight2;
    }

    public String getIssueWidth3() {
        return issueWidth3;
    }

    public void setIssueWidth3(String issueWidth3) {
        this.issueWidth3 = issueWidth3;
    }

    public String getIssueHeight3() {
        return issueHeight3;
    }

    public void setIssueHeight3(String issueHeight3) {
        this.issueHeight3 = issueHeight3;
    }

    public String getFlvTransferCmd() {
        return flvTransferCmd;
    }

    public void setFlvTransferCmd(String flvTransferCmd) {
        this.flvTransferCmd = flvTransferCmd;
    }

    public String getSwfReTransferCmd() {
        return swfReTransferCmd;
    }

    public void setSwfReTransferCmd(String swfReTransferCmd) {
        this.swfReTransferCmd = swfReTransferCmd;
    }

    public String getTmpswfDir() {
        return tmpswfDir;
    }

    public void setTmpswfDir(String tmpswfDir) {
        this.tmpswfDir = tmpswfDir;
    }

    public String getXpdfLanguageDir() {
        return xpdfLanguageDir;
    }

    public void setXpdfLanguageDir(String xpdfLanguageDir) {
        this.xpdfLanguageDir = xpdfLanguageDir;
    }

    public String getIsStat() {
        return isStat;
    }

    public void setIsStat(String isStat) {
        this.isStat = isStat;
    }

    public String getFileFilterPath() {
        return fileFilterPath;
    }

    public void setFileFilterPath(String fileFilterPath) {
        this.fileFilterPath = fileFilterPath;
    }

    public String getSystemVersion() {
        return systemVersion;
    }

    public void setSystemVersion(String systemVersion) {
        this.systemVersion = systemVersion;
    }

    public String getJpgTranferCmd() {
        return jpgTranferCmd;
    }

    public void setJpgTranferCmd(String jpgTranferCmd) {
        this.jpgTranferCmd = jpgTranferCmd;
    }

    public String getNoPrintPdf() {
        return noPrintPdf;
    }

    public void setNoPrintPdf(String noPrintPdf) {
        this.noPrintPdf = noPrintPdf;
    }

    public String getVideoTransferToMp4() {
        return videoTransferToMp4;
    }

    public void setVideoTransferToMp4(String videoTransferToMp4) {
        this.videoTransferToMp4 = videoTransferToMp4;
    }

    public String getSiteMapPath() {
        return siteMapPath;
    }

    public void setSiteMapPath(String siteMapPath) {
        this.siteMapPath = siteMapPath;
    }

    public String getAppleReceiptUrl() {
        return appleReceiptUrl;
    }

    public void setAppleReceiptUrl(String appleReceiptUrl) {
        this.appleReceiptUrl = appleReceiptUrl;
    }

    public String getAppleSandBoxUrl() {
        return appleSandBoxUrl;
    }

    public void setAppleSandBoxUrl(String appleSandBoxUrl) {
        this.appleSandBoxUrl = appleSandBoxUrl;
    }

    public String getKaiJieAppUrl() {
        return kaiJieAppUrl;
    }

    public void setKaiJieAppUrl(String kaiJieAppUrl) {
        this.kaiJieAppUrl = kaiJieAppUrl;
    }

    public String getPhoenixFilePath() {
        return phoenixFilePath;
    }

    public void setPhoenixFilePath(String phoenixFilePath) {
        this.phoenixFilePath = phoenixFilePath;
    }

    public String getMagicEditorPath() {
        return magicEditorPath;
    }

    public void setMagicEditorPath(String magicEditorPath) {
        this.magicEditorPath = magicEditorPath;
    }

    public String getStatServerUrl() {
        return statServerUrl;
    }

    public void setStatServerUrl(String statServerUrl) {
        this.statServerUrl = statServerUrl;
    }
}