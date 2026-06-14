/*    */ package com.pgdp.core.xss;
/*    */ import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
/*    */ import jakarta.servlet.FilterConfig;
/*    */ import jakarta.servlet.ServletException;
/*    */ import jakarta.servlet.ServletRequest;
/*    */ import jakarta.servlet.ServletResponse;
/*    */ import jakarta.servlet.http.HttpServletRequest;
/*    */ import java.io.IOException;
/*    */ import java.util.List;
/*    */ 
/*    */ public class XssFilter implements Filter {
/* 12 */   FilterConfig filterConfig = null;
/*    */   
/* 14 */   private List<String> urlExclusion = null;
/*    */   
/*    */   public void init(FilterConfig filterConfig) throws ServletException {
/* 17 */     this.filterConfig = filterConfig;
/*    */   }
/*    */   
/*    */   public void destroy() {
/* 21 */     this.filterConfig = null;
/*    */   }
/*    */   
/*    */   public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
/* 25 */     HttpServletRequest httpServletRequest = (HttpServletRequest)request;
/* 26 */     String servletPath = httpServletRequest.getServletPath();
/*    */     
/* 28 */     if (this.urlExclusion != null && this.urlExclusion.contains(servletPath)) {
/* 29 */       chain.doFilter(request, response);
/*    */     } else {
/* 31 */       chain.doFilter((ServletRequest)new XssHttpServletRequestWrapper((HttpServletRequest)request), response);
/*    */     } 
/*    */   }
/*    */   
/*    */   public List<String> getUrlExclusion() {
/* 36 */     return this.urlExclusion;
/*    */   }
/*    */   
/*    */   public void setUrlExclusion(List<String> urlExclusion) {
/* 40 */     this.urlExclusion = urlExclusion;
/*    */   }
/*    */ }


/* Location:              \pgdp-core-1.0.0.jar!\com\pgdp\core\xss\XssFilter.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */