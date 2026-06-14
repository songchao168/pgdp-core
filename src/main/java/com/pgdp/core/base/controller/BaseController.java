/*     */ package com.pgdp.core.base.controller;
/*     */ 
/*     */ import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
/*     */ import com.pgdp.core.base.tips.SuccessTip;
/*     */ import com.pgdp.core.base.warpper.BaseControllerWarpper;
/*     */ import com.pgdp.core.page.PageInfoBT;
/*     */ import com.pgdp.core.support.HttpKit;
/*     */ import com.pgdp.core.util.FileUtil;
/*     */ import jakarta.servlet.http.Cookie;
/*     */ import jakarta.servlet.http.HttpServletRequest;
/*     */ import jakarta.servlet.http.HttpServletResponse;
/*     */ import jakarta.servlet.http.HttpSession;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import org.springframework.http.HttpHeaders;
/*     */ import org.springframework.http.HttpStatus;
/*     */ import org.springframework.http.MediaType;
/*     */ import org.springframework.http.ResponseEntity;
/*     */ import org.springframework.util.MultiValueMap;
/*     */ 
/*     */ public class BaseController
/*     */ {
/*  22 */   protected static String SUCCESS = "SUCCESS";
/*  23 */   protected static String ERROR = "ERROR";
/*     */   
/*  25 */   protected static String REDIRECT = "redirect:";
/*  26 */   protected static String FORWARD = "forward:";
/*     */   
/*  28 */   protected static SuccessTip SUCCESS_TIP = new SuccessTip();
/*     */   
/*     */   protected HttpServletRequest getHttpServletRequest() {
/*  31 */     return HttpKit.getRequest();
/*     */   }
/*     */   
/*     */   protected HttpServletResponse getHttpServletResponse() {
/*  35 */     return HttpKit.getResponse();
/*     */   }
/*     */   
/*     */   protected HttpSession getSession() {
/*  39 */     return HttpKit.getRequest().getSession();
/*     */   }
/*     */   
/*     */   protected HttpSession getSession(Boolean flag) {
/*  43 */     return HttpKit.getRequest().getSession(flag.booleanValue());
/*     */   }
/*     */   
/*     */   protected String getPara(String name) {
/*  47 */     return HttpKit.getRequest().getParameter(name);
/*     */   }
/*     */   
/*     */   protected void setAttr(String name, Object value) {
/*  51 */     HttpKit.getRequest().setAttribute(name, value);
/*     */   }
/*     */   
/*     */   protected Integer getSystemInvokCount() {
/*  55 */     return (Integer)getHttpServletRequest().getServletContext().getAttribute("systemCount");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected <T> PageInfoBT<T> packForBT(Page<T> page) {
/*  62 */     return new PageInfoBT(page);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected Object warpObject(BaseControllerWarpper warpper) {
/*  69 */     return warpper.warp();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected void deleteCookieByName(String cookieName) {
/*  76 */     Cookie[] cookies = getHttpServletRequest().getCookies(); byte b; int i; Cookie[] arrayOfCookie1;
/*  77 */     for (i = (arrayOfCookie1 = cookies).length, b = 0; b < i; ) { Cookie cookie = arrayOfCookie1[b];
/*  78 */       if (cookie.getName().equals(cookieName)) {
/*  79 */         Cookie temp = new Cookie(cookie.getName(), "");
/*  80 */         temp.setMaxAge(0);
/*  81 */         getHttpServletResponse().addCookie(temp);
/*     */       } 
/*     */       b++; }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   protected void deleteAllCookie() {
/*  90 */     Cookie[] cookies = getHttpServletRequest().getCookies(); byte b; int i; Cookie[] arrayOfCookie1;
/*  91 */     for (i = (arrayOfCookie1 = cookies).length, b = 0; b < i; ) { Cookie cookie = arrayOfCookie1[b];
/*  92 */       Cookie temp = new Cookie(cookie.getName(), "");
/*  93 */       temp.setMaxAge(0);
/*  94 */       getHttpServletResponse().addCookie(temp);
/*     */       b++; }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected ResponseEntity<byte[]> renderFile(String fileName, String filePath) {
/* 105 */     byte[] bytes = FileUtil.toByteArray(filePath);
/* 106 */     return renderFile(fileName, bytes);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected ResponseEntity<byte[]> renderFile(String fileName, byte[] fileBytes) {
/* 116 */     String dfileName = null;
/*     */     try {
/* 118 */       dfileName = new String(fileName.getBytes("gb2312"), "iso8859-1");
/* 119 */     } catch (UnsupportedEncodingException e) {
/* 120 */       e.printStackTrace();
/*     */     } 
/* 122 */     HttpHeaders headers = new HttpHeaders();
/* 123 */     headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
/* 124 */     headers.setContentDispositionFormData("attachment", dfileName);
/* 125 */     return new ResponseEntity(fileBytes, (MultiValueMap)headers, HttpStatus.CREATED);
/*     */   }
/*     */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\base\controller\BaseController.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */