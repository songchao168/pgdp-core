/*    */ package com.pgdp.core.base.controller;
/*    */ 
/*    */ import jakarta.servlet.ServletRequest;
/*    */ import jakarta.servlet.ServletResponse;
/*    */ import jakarta.servlet.http.HttpServletRequest;
/*    */ import jakarta.servlet.http.HttpServletResponse;
/*    */ import java.util.Map;
/*    */ import org.springframework.web.servlet.View;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GunsErrorView
/*    */   implements View
/*    */ {
/*    */   public String getContentType() {
/* 19 */     return "text/html";
/*    */   }
/*    */ 
/*    */   
/*    */   public void render(Map<String, ?> map, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws Exception {
/* 24 */     httpServletRequest.getRequestDispatcher("/global/error").forward((ServletRequest)httpServletRequest, (ServletResponse)httpServletResponse);
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\base\controller\GunsErrorView.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */